package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.BinderC1113630eyc;
import X.C1113830eyw;
import X.C432850GrQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S6000000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;

/* loaded from: classes2.dex */
public final class CutSameReporter extends BinderC1113630eyc {
    public final String c;

    public CutSameReporter() {
        super("cutsame.aweme");
        this.c = "cutsame.aweme";
    }

    @Override // X.BinderC1113630eyc, com.ss.android.ugc.cut_reportor_interface.ICutReporter
    public final void report(int i, String str, String str2, String str3, String str4, String str5, String str6) throws NumberFormatException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str7 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" : ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(str6);
        C1113830eyw.LIZ(str7, StringBuilderCache.release(sb));
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 1002) {
                            int i8 = -1;
                            switch (i) {
                                case 1004:
                                    try {
                                        CreativeMonitorExperiment.LJII("click_mv_next_end", new ALambdaS60S1000000_9(str2, 48));
                                        if (str2 != null) {
                                            i8 = Integer.parseInt(str2);
                                        }
                                        C432850GrQ.LIZ(0, i8, "cutsame_concat", "", true);
                                        break;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.cut1.cut3", "r", "java/lang/Exception", ProfileManager.VERSION);
                                        return;
                                    }
                                case 1005:
                                    try {
                                        CreativeMonitorExperiment.LJII("click_mv_next_end", new ALambdaS60S1000000_9(str3, 47));
                                        if (str != null) {
                                            i2 = Integer.parseInt(str);
                                        } else {
                                            i2 = -199;
                                        }
                                        if (str3 != null) {
                                            i8 = Integer.parseInt(str3);
                                        }
                                        C432850GrQ.LIZ(i2, i8, "cutsame_concat", str2, false);
                                        break;
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.mv.cut1.cut3", "r", "java/lang/Exception", ProfileManager.VERSION);
                                        return;
                                    }
                                case 1006:
                                    try {
                                        CreativeMonitorExperiment.LJII("click_mv_next_end", new ALambdaS60S1000000_9(str, 49));
                                        break;
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.mv.cut1.cut3", "r", "java/lang/Exception", ProfileManager.VERSION);
                                        return;
                                    }
                                case 1007:
                                    try {
                                        if (str == null) {
                                            if (str2 != null) {
                                                i4 = Integer.parseInt(str2);
                                            } else {
                                                i4 = 0;
                                            }
                                            if (str3 != null) {
                                                i5 = Integer.parseInt(str3);
                                            } else {
                                                i5 = 0;
                                            }
                                            int i9 = i4 + i5;
                                            if (str4 != null) {
                                                i6 = Integer.parseInt(str4);
                                            } else {
                                                i6 = 0;
                                            }
                                            i3 = i9 + i6;
                                        } else {
                                            i3 = Integer.parseInt(str);
                                        }
                                        C432850GrQ.LIZ(0, i3, "cutsame_preview", "", true);
                                        break;
                                    } catch (Exception e4) {
                                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.mv.cut1.cut3", "r", "java/lang/Exception", ProfileManager.VERSION);
                                        return;
                                    }
                                case 1008:
                                    if (str == null) {
                                        i7 = -1;
                                    } else {
                                        try {
                                            i7 = Integer.parseInt(str);
                                        } catch (Exception e5) {
                                            try {
                                                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.mv.cut1.cut3", "r", "java/lang/Exception", ProfileManager.VERSION);
                                                return;
                                            } catch (Exception e6) {
                                                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.mv.cut1.cut3", "r", "java/lang/Exception", ProfileManager.VERSION);
                                                return;
                                            }
                                        }
                                    }
                                    C432850GrQ.LIZ(i7, -1, "cutsame_preview", str2, false);
                                    break;
                                case 1009:
                                    CreativeMonitorExperiment.LJII("enter_mv_preview_page", AFLambdaS362S0000000_9.get$arr$(565));
                                    break;
                                case 1010:
                                    CreativeMonitorExperiment.LJII("edit_mv_text", AFLambdaS362S0000000_9.get$arr$(566));
                                    break;
                                case 1011:
                                    CreativeMonitorExperiment.LJII("select_mv_text", new ALambdaS60S1000000_9(str, 54));
                                    break;
                                case 1012:
                                    CreativeMonitorExperiment.LJII("edit_mv_single_text", new ALambdaS60S1000000_9(str, 53));
                                    break;
                                case 1013:
                                    CreativeMonitorExperiment.LJII("complete_mv_text", new ALambdaS60S1000000_9(str, 51));
                                    break;
                                case 1014:
                                    CreativeMonitorExperiment.LJII("save_mv_text", AFLambdaS362S0000000_9.get$arr$(567));
                                    break;
                                case 1015:
                                    CreativeMonitorExperiment.LJII("cancel_mv_text", new ALambdaS60S1000000_9(str2, 52));
                                    break;
                                case 1016:
                                    CreativeMonitorExperiment.LJII("edit_mv_material", new ALambdaS60S1000000_9(str, 46));
                                    break;
                                case 1017:
                                    CreativeMonitorExperiment.LJII("replace_mv_material", new ALambdaS60S1000000_9(str, 56));
                                    break;
                                case 1018:
                                    CreativeMonitorExperiment.LJII("edit_mv_time_window", new ALambdaS60S1000000_9(str, 45));
                                    break;
                                case 1019:
                                    CreativeMonitorExperiment.LJII("edit_mv_pic", new ALambdaS60S1000000_9(str, 44));
                                    break;
                                case 1020:
                                    CreativeMonitorExperiment.LJII("save_mv_material", new ALambdaS60S1000000_9(str, 55));
                                    break;
                                case 1021:
                                    CreativeMonitorExperiment.LJII("cancel_mv_material", new ALambdaS21S2000000_9(str, str2, 16));
                                    break;
                                case 1022:
                                    CreativeMonitorExperiment.LJII("mv_click_back", new ALambdaS60S1000000_9(str, 50));
                                    break;
                            }
                            return;
                        }
                        CreativeMonitorExperiment.LJII("click_mv_next", AFLambdaS362S0000000_9.get$arr$(564));
                        return;
                    }
                    CreativeMonitorExperiment.LJII("cutsame_fetch_effect", new ALambdaS0S6000000_9(str, str2, str3, str4, str5, str6, 3));
                    return;
                }
                CreativeMonitorExperiment.LJII("cutsame_decode_template", new ALambdaS0S6000000_9(str, str2, str3, str4, str5, str6, 2));
                return;
            }
            CreativeMonitorExperiment.LJII("cutsame_unzip_template", new ALambdaS0S6000000_9(str, str2, str3, str4, str5, str6, 1));
            return;
        }
        CreativeMonitorExperiment.LJII("cutsame_download_zip", new ALambdaS0S6000000_9(str, str2, str3, str4, str5, str6, 0));
    }
}
