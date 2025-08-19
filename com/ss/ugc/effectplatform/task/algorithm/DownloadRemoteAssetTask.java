package com.ss.ugc.effectplatform.task.algorithm;

import X.C1793080weV;
import X.C2314451Fbs;
import X.C2314461Fbt;
import X.C2314471Fbu;
import X.C2314511Fby;
import X.C2314521Fbz;
import X.C2314551Fc2;
import X.C2314631FcA;
import X.C2315531Fdc;
import X.C2318031Fhe;
import X.InterfaceC2316021FeP;
import X.InterfaceC2316061FeT;
import X.InterfaceC2316341Fev;
import X.InterfaceC965670b7y;
import X.InterfaceExecutorC20350214dF;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.cache.KNCKCacheManager;
import com.ss.ugc.effectplatform.download.DownloadType;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.FileCompressType;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.util.EffectUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class DownloadRemoteAssetTask extends BaseTask {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final EffectConfig LJIIIZ;
    public final Effect LJIIJ;
    public final InterfaceExecutorC20350214dF LJIIJJI;
    public final C2315531Fdc LJIIL;
    public final String LJIILIIL;
    public C2314451Fbs LJIILJJIL;
    public final C1793080weV LJIILL;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015f  */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.1Fbp] */
    @Override // com.ss.ugc.effectplatform.task.BaseTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws com.ss.ugc.effectplatform.exception.NetException {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.algorithm.DownloadRemoteAssetTask.LIZLLL():void");
    }

    public final void LJIIJ(RemoteAssetModel remoteAssetModel, ExceptionResult exceptionResult) {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RemoteAsset][下载][Failed][");
        sb.append(remoteAssetModel);
        sb.append("][");
        sb.append((Object) exceptionResult.LIZIZ);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        String str = null;
        C2318031Fhe.LIZIZ("JKL", strRelease, null);
        List<String> file_url = remoteAssetModel.getFile_url();
        if (file_url != null && (!file_url.isEmpty())) {
            str = file_url.get(0);
        }
        InterfaceC965670b7y interfaceC965670b7y = this.LJIIIZ.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            Effect effect = this.LJIIJ;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("size", 0);
            String str2 = "";
            if (str == null) {
                str = "";
            }
            pairArr[1] = TuplesKt.to("download_url", str);
            pairArr[2] = TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ));
            String str3 = exceptionResult.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            pairArr[3] = TuplesKt.to("error_msg", str2);
            C2314631FcA.LJIILIIL(interfaceC965670b7y, false, effect, remoteAssetModel, MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long LJIIIZ(RemoteAssetModel remoteAssetModel, int i) throws Throwable {
        FileCompressType type;
        String filePath;
        String str;
        boolean z;
        long j;
        INetworkClient iNetworkClient = this.LJIIIZ.LJIL.LIZ;
        if (iNetworkClient == null) {
            return -4L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final C2314521Fbz c2314521Fbz = new C2314521Fbz(remoteAssetModel, iNetworkClient, this.LJIIIZ);
        FileCompressType.Companion.getClass();
        if (i > 0 && i < FileCompressType.values().length) {
            type = FileCompressType.values()[i];
        } else {
            type = FileCompressType.ORIGIN;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("特效: ");
        sb.append((Object) this.LJIILIIL);
        sb.append(" - RA名: ");
        sb.append(remoteAssetModel.getName());
        String tag = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        List<String> file_url = c2314521Fbz.LIZ.getFile_url();
        if (file_url != null && !file_url.isEmpty()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(file_url);
            String str2 = (String) arrayList.remove(0);
            FileCompressType fileCompressType = FileCompressType.ZIP;
            if (type == fileCompressType) {
                filePath = Intrinsics.stringPlus(c2314521Fbz.LIZ.getFilePath(), ".zip");
            } else {
                filePath = c2314521Fbz.LIZ.getFilePath();
            }
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[RemoteAsset][下载][配置][资源名称：");
            sb2.append(c2314521Fbz.LIZ.getName());
            sb2.append(", 资源类型：");
            sb2.append(c2314521Fbz.LIZ.getResource_type());
            sb2.append(", 压缩类型：");
            sb2.append(type);
            sb2.append(", 存储路径：");
            sb2.append((Object) c2314521Fbz.LIZ.getFilePath());
            sb2.append(", 解压模式：");
            if (type == fileCompressType) {
                str = "需解压";
            } else {
                str = "直接使用";
            }
            sb2.append(str);
            sb2.append(", 主下载链接：");
            sb2.append(str2);
            sb2.append(", 备用链接：");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
            sb2.append(']');
            String strRelease = StringBuilderCache.release(sb2);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
            C2314551Fc2 c2314551Fc2 = new C2314551Fc2(str2, arrayList, tag);
            c2314551Fc2.LIZLLL = filePath;
            c2314551Fc2.LJ = new InterfaceC2316021FeP() { // from class: X.1Fc4
                @Override // X.C12NU
                public final void onProgress(int i2, long j2) {
                }

                @Override // X.InterfaceC2316021FeP
                public final void onStart() {
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Exception] */
                @Override // X.InterfaceC2316021FeP
                public final void LIZ(C2315911FeE result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (!result.LIZ()) {
                        objectRef.element = result.LJFF;
                    }
                }
            };
            if (type == fileCompressType) {
                z = true;
            } else {
                z = false;
            }
            C2314511Fby c2314511Fby = new C2314511Fby();
            INetworkClient networkClient = c2314521Fbz.LIZIZ;
            Intrinsics.checkNotNullParameter(networkClient, "networkClient");
            c2314511Fby.LIZIZ = networkClient;
            c2314511Fby.LIZJ = DownloadType.REMOTE_ASSET;
            c2314511Fby.LIZ = new InterfaceC2316061FeT() { // from class: X.1Fbx
                @Override // X.InterfaceC2316061FeT
                public final String LIZ(C2315921FeF inputStream, long j2, InterfaceC2316021FeP interfaceC2316021FeP) {
                    Intrinsics.checkNotNullParameter(inputStream, "inputStream");
                    String filePath2 = c2314521Fbz.LIZ.getFilePath();
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[RemoteAsset][下载][写入数据库][资源名称：");
                    sb3.append(c2314521Fbz.LIZ.getName());
                    sb3.append(", 资源类型：");
                    sb3.append(c2314521Fbz.LIZ.getResource_type());
                    sb3.append(", 存储路径：");
                    sb3.append((Object) c2314521Fbz.LIZ.getFilePath());
                    sb3.append("][文件是否存在: ");
                    FileManager.LIZ.getClass();
                    sb3.append(FileManager.LIZLLL(filePath2));
                    sb3.append(']');
                    String strRelease2 = StringBuilderCache.release(sb3);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZ("JKL", strRelease2);
                    KNCKCacheManager kNCKCacheManagerLIZ = C2314371Fbk.LIZ(c2314521Fbz.LIZJ.LJJIJIIJI);
                    if (kNCKCacheManagerLIZ != null) {
                        kNCKCacheManagerLIZ.LIZ(new C2314401Fbn(c2314521Fbz.LIZ));
                    }
                    return filePath2;
                }
            };
            if (z) {
                final EffectConfig effectConfig = c2314521Fbz.LIZJ;
                final RemoteAssetModel remoteAssetModel2 = c2314521Fbz.LIZ;
                c2314511Fby.LIZLLL = new InterfaceC2316341Fev(remoteAssetModel2, effectConfig) { // from class: X.1Fc7
                    public final RemoteAssetModel LIZ;

                    @Override // X.InterfaceC2316341Fev
                    public final boolean LIZ(String zipFilePath) throws Exception {
                        String filePath2;
                        String strLIZ;
                        String name;
                        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
                        RemoteAssetModel remoteAssetModel3 = this.LIZ;
                        if (remoteAssetModel3 == null) {
                            filePath2 = null;
                        } else {
                            filePath2 = remoteAssetModel3.getFilePath();
                        }
                        boolean z2 = false;
                        if (filePath2 == null || C2315281FdD.LJIIIIZZ(zipFilePath) == null || (strLIZ = C2315281FdD.LIZ(filePath2)) == null) {
                            return false;
                        }
                        try {
                            FileManager.LIZ.getClass();
                            FileManager.LJIILJJIL(strLIZ);
                            C2314821FcT.LIZ.getClass();
                            if (C2314821FcT.LJIIIZ(zipFilePath, strLIZ).LIZ) {
                                RemoteAssetModel remoteAssetModel4 = this.LIZ;
                                if (remoteAssetModel4 == null || (name = remoteAssetModel4.getName()) == null) {
                                    name = "RemoteAsset";
                                }
                                EffectUtilsKt.LIZLLL(strLIZ, name);
                                if (C2315281FdD.LJIIIZ(strLIZ, filePath2, true)) {
                                    z2 = true;
                                }
                            }
                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[RemoteAsset][下载][Unzip][Path: ");
                            sb3.append(filePath2);
                            sb3.append("][Suc: ");
                            sb3.append(z2);
                            sb3.append(']');
                            String strRelease2 = StringBuilderCache.release(sb3);
                            c2318031Fhe2.getClass();
                            C2318031Fhe.LIZ("JKL", strRelease2);
                            FileManager.LJIILJJIL(zipFilePath);
                            if (!z2) {
                                FileManager.LJIILJJIL(strLIZ);
                                FileManager.LJIILJJIL(filePath2);
                            }
                            return z2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.do.RemoteAssetUnZipper", "exe1unz", "java/lang/Exception", ProfileManager.VERSION);
                            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[RemoteAsset][下载][Unzip][Failed][");
                            sb4.append(zipFilePath);
                            sb4.append(']');
                            String strRelease3 = StringBuilderCache.release(sb4);
                            c2318031Fhe3.getClass();
                            C2318031Fhe.LIZIZ("JKL", strRelease3, null);
                            FileManager.LIZ.getClass();
                            FileManager.LJIILJJIL(strLIZ);
                            FileManager.LJIILJJIL(filePath2);
                            throw e;
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        this.LIZ = remoteAssetModel2;
                    }
                };
            }
            NetResponse netResponseLIZIZ = c2314511Fby.LIZ().LIZIZ(c2314551Fc2);
            int i2 = netResponseLIZIZ.LIZ;
            if (i2 == 200) {
                j = netResponseLIZIZ.LIZJ;
            } else if (i2 == 206) {
                j = -2;
            } else if (i2 == 600) {
                j = -3;
            } else {
                Throwable th = (Throwable) objectRef.element;
                if (th == null) {
                    j = -1;
                } else {
                    throw th;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[RemoteAsset][下载][下载完成][");
            sb3.append((Object) this.LJIILIIL);
            sb3.append("][Effect_ID:");
            sb3.append(this.LJIIJ.getEffect_id());
            sb3.append("][Panel:");
            sb3.append(this.LJIIJ.getPanel());
            sb3.append("][");
            sb3.append(remoteAssetModel.getFile_uri());
            sb3.append("][Size:");
            sb3.append(j);
            sb3.append("][耗时:");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb3.append("][");
            sb3.append(remoteAssetModel.getName());
            sb3.append(']');
            C2318031Fhe.LIZLLL("JKL", StringBuilderCache.release(sb3));
            return j;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("RemoteAsset ");
        sb4.append(c2314521Fbz.LIZ.getName());
        sb4.append(" download url is empty! type: ");
        sb4.append(type);
        throw new RuntimeException(StringBuilderCache.release(sb4));
    }

    public final void LJIIJJI(RemoteAssetModel remoteAssetModel, C2314471Fbu c2314471Fbu, long j, long j2) {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RemoteAsset][下载][Suc][");
        sb.append(remoteAssetModel);
        sb.append("][耗时:");
        sb.append(C2314461Fbt.LIZ() - c2314471Fbu.LIZ);
        sb.append("][大小:");
        sb.append(j2);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("JKL", strRelease);
        long jLIZ = C2314461Fbt.LIZ() - j;
        InterfaceC965670b7y interfaceC965670b7y = this.LJIIIZ.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJIILIIL(interfaceC965670b7y, true, this.LJIIJ, remoteAssetModel, MapsKt__MapsKt.mapOf(TuplesKt.to("size", Long.valueOf(j2)), TuplesKt.to("duration", Long.valueOf(jLIZ))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadRemoteAssetTask(EffectConfig effectConfig, Effect effect, InterfaceExecutorC20350214dF interfaceExecutorC20350214dF, C2315531Fdc c2315531Fdc, String str) {
        super(str, effectConfig.LJJJ);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = effect;
        this.LJIIJJI = interfaceExecutorC20350214dF;
        this.LJIIL = c2315531Fdc;
        this.LJIILIIL = str;
        this.LJIILL = new C1793080weV(0);
    }
}
