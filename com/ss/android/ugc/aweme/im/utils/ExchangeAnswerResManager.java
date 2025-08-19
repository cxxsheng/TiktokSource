package com.ss.android.ugc.aweme.im.utils;

import X.C1402290mUC;
import X.C1738690vEm;
import X.C19586211dJ;
import X.C559630LqQ;
import X.InterfaceC1402330mUG;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.download.wrapper.DownloadSceneStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTrans;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTransList;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS8S2101000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExchangeAnswerResManager {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1738690vEm.LIZ());
        sb.append("exchange_answer");
        sb.append(File.separator);
        LIZ = StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(str);
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("exchangeAnswer, fileName = ");
        sb2.append(str);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.io.File r8) {
        /*
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5 = 0
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Exception -> L67
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L67
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L67
            r0.<init>(r8)     // Catch: java.lang.Exception -> L67
            r7.<init>(r0, r1)     // Catch: java.lang.Exception -> L67
            boolean r0 = r7 instanceof java.io.BufferedReader     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L19
            java.io.BufferedReader r7 = (java.io.BufferedReader) r7     // Catch: java.lang.Exception -> L67
            goto L21
        L19:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L67
            r0 = 8192(0x2000, float:1.14794E-41)
            r1.<init>(r7, r0)     // Catch: java.lang.Exception -> L67
            r7 = r1
        L21:
            r4 = 0
        L22:
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.im.sdk.abtest.ImExchangeAnswerSetting.LIZIZ     // Catch: java.lang.Exception -> L67
            java.lang.Object r0 = r3.getValue()     // Catch: java.lang.Exception -> L67
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L67
            java.lang.String r2 = "max_count"
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L3d
            int r0 = r0.length()     // Catch: java.lang.Exception -> L67
            r1 = 1
            if (r0 != 0) goto L3f
            r0 = 1
            goto L40
        L3d:
            r1 = 0
            goto L42
        L3f:
            r0 = 0
        L40:
            if (r0 != r1) goto L3d
        L42:
            if (r1 != 0) goto L57
            java.lang.Object r0 = r3.getValue()     // Catch: java.lang.Exception -> L67
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L67
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L57
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L67
            goto L59
        L57:
            r0 = 300(0x12c, float:4.2E-43)
        L59:
            if (r4 >= r0) goto L78
            java.lang.String r0 = r7.readLine()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L78
            r6.add(r0)     // Catch: java.lang.Exception -> L67
            int r4 = r4 + 1
            goto L22
        L67:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.ut.exc9"
            java.lang.String r2 = "gelimqueli"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 14
            X.C559630LqQ.LJI(r4, r5, r5, r0)
        L78:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.ExchangeAnswerResManager.LIZ(java.io.File):java.util.List");
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [X.02hb] */
    public static void LIZJ(Map allBusinessData) {
        int i;
        AnswerTransList answerTransList;
        List<AnswerTrans> listLIZ;
        List<String> listEmptyList;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(allBusinessData, "allBusinessData");
        ArrayList arrayList = new ArrayList();
        Iterator it = allBusinessData.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object value = ((Map.Entry) it.next()).getValue();
            if ((value instanceof AnswerTransList) && (answerTransList = (AnswerTransList) value) != null && (listLIZ = answerTransList.LIZ()) != null) {
                for (AnswerTrans answerTrans : listLIZ) {
                    String url = answerTrans.LJ();
                    String lastPathSegment = Uri.parse(answerTrans.LJ()).getLastPathSegment();
                    String strLJFF = answerTrans.LJFF();
                    int iLIZJ = answerTrans.LIZJ();
                    if (strLJFF != null && strLJFF.length() != 0 && url != null && url.length() != 0 && lastPathSegment != null && lastPathSegment.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(lastPathSegment);
                        sb.append('_');
                        sb.append(strLJFF);
                        sb.append('_');
                        sb.append(iLIZJ);
                        sb.append(".txt");
                        final String fileName = StringBuilderCache.release(sb);
                        arrayList.add(fileName);
                        if (LIZIZ(fileName) != null) {
                            try {
                                String strLIZIZ = LIZIZ(fileName);
                                if (strLIZIZ != null) {
                                    listEmptyList = LIZ(new File(strLIZIZ));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("exchangeAnswer, write file result size = ");
                                    sb2.append(((ArrayList) listEmptyList).size());
                                    IMLog.i(StringBuilderCache.release(sb2));
                                } else {
                                    listEmptyList = null;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.exc9", "gexc3ansqueli", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            answerTrans.LJI(listEmptyList);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("exchangeAnswer question ");
                            sb3.append(lastPathSegment);
                            sb3.append('_');
                            sb3.append(strLJFF);
                            sb3.append('_');
                            sb3.append(iLIZJ);
                            sb3.append(" already down  question size = ");
                            List<String> listLIZLLL = answerTrans.LIZLLL();
                            if (listLIZLLL != null) {
                                numValueOf = Integer.valueOf(listLIZLLL.size());
                            } else {
                                numValueOf = null;
                            }
                            sb3.append(numValueOf);
                            IMLog.i(StringBuilderCache.release(sb3));
                        } else {
                            final ALambdaS8S2101000_34 aLambdaS8S2101000_34 = new ALambdaS8S2101000_34(lastPathSegment, strLJFF, iLIZJ, answerTrans, 1);
                            final ?? r10 = new InterfaceC1402330mUG() { // from class: X.02hb
                                @Override // X.InterfaceC1402330mUG
                                public final void onCanceled() {
                                }

                                @Override // X.InterfaceC1402330mUG
                                public final void onFailed(Throwable th) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("exchangeAnswer downTxtFile onFailed throwable = ");
                                    sb4.append(th);
                                    IMLog.LIZJ(StringBuilderCache.release(sb4));
                                    if (th == null) {
                                        return;
                                    }
                                    C559630LqQ.LJI(th, false, false, 14);
                                }

                                @Override // X.InterfaceC1402330mUG
                                public final void onProgress(float f) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("exchangeAnswer downTxtFile onFailed progress = ");
                                    sb4.append(f);
                                    IMLog.LIZJ(StringBuilderCache.release(sb4));
                                }

                                @Override // X.InterfaceC1402330mUG
                                public final void onCompleted(File file) {
                                    String absolutePath;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("exchangeAnswer downTxtFile onCompleted file = ");
                                    if (file != null) {
                                        absolutePath = file.getAbsolutePath();
                                    } else {
                                        absolutePath = null;
                                    }
                                    sb4.append(absolutePath);
                                    IMLog.i(StringBuilderCache.release(sb4));
                                    Function1<File, Unit> function1 = aLambdaS8S2101000_34;
                                    if (function1 != null) {
                                        function1.invoke(file);
                                    }
                                }
                            };
                            DownloadSceneStub type = DownloadSceneStub.DEFAULT;
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(fileName, "fileName");
                            Intrinsics.checkNotNullParameter(type, "type");
                            final String str = LIZ;
                            if (str != null) {
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                C19586211dJ c19586211dJWith = platformAbility.getDownload().with(url);
                                c19586211dJWith.LIZIZ.name(fileName);
                                c19586211dJWith.LIZIZ.savePath(str);
                                c19586211dJWith.LIZIZ.monitorScene("im_exchange_answer_from_im");
                                c19586211dJWith.LIZIZ.retryCount(1);
                                c19586211dJWith.LIZIZ.subThreadListener(new C1402290mUC() { // from class: X.0mUE
                                    @Override // X.C1402290mUC, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onCanceled(DownloadInfo downloadInfo) {
                                        super.onCanceled(downloadInfo);
                                        InterfaceC1402330mUG interfaceC1402330mUG = r10;
                                        if (interfaceC1402330mUG != null) {
                                            interfaceC1402330mUG.onCanceled();
                                        }
                                    }

                                    @Override // X.C1402290mUC, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onStart(DownloadInfo downloadInfo) {
                                        super.onStart(downloadInfo);
                                        InterfaceC1402330mUG interfaceC1402330mUG = r10;
                                        if (interfaceC1402330mUG != null) {
                                            interfaceC1402330mUG.onProgress(0.0f);
                                        }
                                    }

                                    @Override // X.C1402290mUC, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onProgress(DownloadInfo downloadInfo) {
                                        float downloadProcess;
                                        super.onProgress(downloadInfo);
                                        InterfaceC1402330mUG interfaceC1402330mUG = r10;
                                        if (interfaceC1402330mUG != null) {
                                            if (downloadInfo != null) {
                                                downloadProcess = downloadInfo.getDownloadProcess();
                                            } else {
                                                downloadProcess = 0.0f;
                                            }
                                            interfaceC1402330mUG.onProgress(downloadProcess / 100.0f);
                                        }
                                    }

                                    @Override // X.C1402290mUC, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onSuccessed(DownloadInfo downloadInfo) {
                                        String url2;
                                        super.onSuccessed(downloadInfo);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("download success url:");
                                        String url3 = null;
                                        if (downloadInfo != null) {
                                            url2 = downloadInfo.getUrl();
                                        } else {
                                            url2 = null;
                                        }
                                        sb4.append(url2);
                                        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb4));
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(" exchangeAnswer download success url:");
                                        if (downloadInfo != null) {
                                            url3 = downloadInfo.getUrl();
                                        }
                                        sb5.append(url3);
                                        IMLog.i(StringBuilderCache.release(sb5));
                                        if (downloadInfo != null) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append(str);
                                            sb6.append(File.separator);
                                            sb6.append(fileName);
                                            File file = new File(StringBuilderCache.release(sb6));
                                            boolean zExists = file.exists();
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("res is ready:");
                                            sb7.append(zExists);
                                            IMLog.i("IMWidget.Download", StringBuilderCache.release(sb7));
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append(" exchangeAnswer res is ready:");
                                            sb8.append(zExists);
                                            IMLog.i(StringBuilderCache.release(sb8));
                                            InterfaceC1402330mUG interfaceC1402330mUG = r10;
                                            if (interfaceC1402330mUG != null) {
                                                interfaceC1402330mUG.onCompleted(file);
                                            }
                                        }
                                    }

                                    @Override // X.C1402290mUC, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                        super.onFailed(downloadInfo, baseException);
                                        InterfaceC1402330mUG interfaceC1402330mUG = r10;
                                        if (interfaceC1402330mUG != null) {
                                            interfaceC1402330mUG.onFailed(baseException);
                                        }
                                    }
                                });
                                c19586211dJWith.LIZIZ.autoRemoveListener(true);
                                c19586211dJWith.LJJIIJZLJL(type);
                                platformAbility.getDownload().getDownloadId(url, str);
                            }
                        }
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("exchangeAnswer question textUrl = ");
                        sb4.append(lastPathSegment);
                        sb4.append(",version = ");
                        sb4.append(strLJFF);
                        sb4.append(" , priority = ");
                        sb4.append(iLIZJ);
                        IMLog.LIZJ(StringBuilderCache.release(sb4));
                    }
                }
            }
        }
        File[] fileArrListFiles = new File(LIZ).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!arrayList.contains(file.getName())) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("exchangeAnswer delete file = ");
                    sb5.append(file.getName());
                    IMLog.i(StringBuilderCache.release(sb5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
    }
}
