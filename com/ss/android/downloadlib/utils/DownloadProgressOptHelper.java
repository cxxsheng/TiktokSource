package com.ss.android.downloadlib.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;

/* loaded from: classes35.dex */
public class DownloadProgressOptHelper {

    public static class SingleTonHolder {
        public static DownloadProgressOptHelper INSTANCE = new DownloadProgressOptHelper();
    }

    public DownloadProgressOptHelper() {
    }

    public static DownloadProgressOptHelper getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    private int getSecondHalfOptResultType1(int i) {
        return (int) ((Math.pow(i - 50, 3.0d) * 4.0E-4d) + 50.0d);
    }

    private int getSecondHalfOptResultType2(int i) {
        return (int) ((Math.pow(i - 50, 4.0d) * 8.0E-6d) + 50.0d);
    }

    private int getSecondHalfOptResultType3(int i) {
        return (int) ((Math.pow(i - 50, 5.0d) * 1.6E-7d) + 50.0d);
    }

    private int getLambertOptResult(int i) {
        double d = i;
        double d2 = d * 0.15d;
        try {
            return (int) ((LamberHelper.branchNeg1(d2 * Math.exp(7.5d - d2)) / 0.15d) + d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadProgressOptHelper", "getLambertOptResult", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "calculate lambert error");
            return i;
        }
    }

    private double getChangedBottomLogResult(double d, double d2) {
        return Math.log(d) / Math.log(d2);
    }

    public int getRandomStartPercent(int i, int i2) {
        long jCurrentTimeMillis;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    TTDownloaderMonitor.inst().monitorException(false, null, "下发的随机起点进度策略错误，未命中任何策略");
                    return i2;
                }
                jCurrentTimeMillis = (System.currentTimeMillis() % 5) + 4;
            } else {
                jCurrentTimeMillis = (System.currentTimeMillis() % 4) + 3;
            }
        } else {
            jCurrentTimeMillis = (System.currentTimeMillis() % 3) + 2;
        }
        return (int) jCurrentTimeMillis;
    }

    private int getLogOptResult(int i, int i2, int i3, int i4) {
        if (i >= 1) {
            if (i2 <= 1) {
                return (int) (getChangedBottomLogResult(i, i4) * i3);
            }
            double changedBottomLogResult = i;
            int i5 = 0;
            do {
                changedBottomLogResult = getChangedBottomLogResult(changedBottomLogResult, i4) * i3;
                i5++;
            } while (i5 < i2);
            return (int) changedBottomLogResult;
        }
        return i;
    }

    private int getSqrtOptResult(int i, int i2, int i3, int i4) {
        if (i2 <= 1) {
            return (int) (Math.sqrt(i * i4) * i3);
        }
        double d = i;
        int i5 = 0;
        while (true) {
            double dSqrt = Math.sqrt(d * i4);
            while (true) {
                d = dSqrt * i3;
                i5++;
                if (i5 < i2) {
                    if (i5 != 0) {
                        dSqrt = Math.sqrt(d);
                    }
                } else {
                    return (int) d;
                }
            }
        }
    }

    private int getPieceOptResult(int i, int i2, int i3, int i4) {
        if (i > 0) {
            if (i <= 50) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        TTDownloaderMonitor.inst().monitorException(false, null, "分段函数的上半段未指定伪装策略");
                        return i;
                    }
                    return getLogOptResult(i, i4, 50, 50);
                }
                return getSqrtOptResult(i, 3, 5, 128);
            }
            if (i < 100) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            TTDownloaderMonitor.inst().monitorException(false, null, "分段函数的下半段未指定伪装策略");
                            return i;
                        }
                        return getSecondHalfOptResultType3(i);
                    }
                    return getSecondHalfOptResultType2(i);
                }
                return getSecondHalfOptResultType1(i);
            }
            return i;
        }
        return i;
    }

    public int getOptProgress(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        TTDownloaderMonitor.inst().monitorException(false, null, "下发的伪装策略无效，没有命中任何策略");
                        return i2;
                    }
                    return getPieceOptResult(i2, i4, i5, i6);
                }
                return getLambertOptResult(i2);
            }
            return getLogOptResult(i2, i3, 50, 10);
        }
        return getSqrtOptResult(i2, i3, 10, 1);
    }
}
