package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline;

import X.C1740710vI2;
import X.C2360901HNd;
import X.C2385351IJe;
import X.C2385361IJf;
import X.C2385391IJi;
import X.C2385401IJj;
import X.InterfaceC1101530ef6;
import X.InterfaceC2385431IJm;
import X.InterfaceC2385471IJq;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.RequestLevel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public abstract class AbsInlineManager implements IInlineManager {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public final String LIZJ;

    public abstract C2385361IJf LIZLLL();

    public AbsInlineManager() {
        String str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getAbsolutePath() + "/im/inline";
        this.LIZJ = str;
        try {
            if (!new File(str).exists()) {
                new File(str).mkdirs();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl1.abs67", "<i", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("inline/PhotoInlineManager create dir failed " + e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1IJh] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1IJd] */
    public static C2385361IJf LIZJ(final C2385401IJj delegateProducer) {
        Intrinsics.checkNotNullParameter(delegateProducer, "delegateProducer");
        final ?? r0 = new InterfaceC2385431IJm<String>(delegateProducer) { // from class: X.1IJh
            public final InterfaceC2385431IJm<byte[]> LIZ;

            {
                Intrinsics.checkNotNullParameter(delegateProducer, "delegate");
                this.LIZ = delegateProducer;
            }

            @Override // X.InterfaceC2385431IJm
            public final void LIZ(final InterfaceC1101530ef6<String> consumer, final InterfaceC2385461IJp context, RequestLevel requestLevel) {
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(requestLevel, "requestLevel");
                context.LIZ("InlineBase64Producer call next");
                this.LIZ.LIZ(new InterfaceC1101530ef6<byte[]>() { // from class: X.0ef9
                    @Override // X.InterfaceC1101530ef6
                    public final void onResult(byte[] bArr) {
                        byte[] bArr2 = bArr;
                        context.LIZ("InlineBase64Producer onResult");
                        if (bArr2 != null) {
                            consumer.onResult(Base64.encodeToString(bArr2, 0));
                        } else {
                            consumer.onResult(null);
                        }
                    }
                }, context, RequestLevel.FullFetch);
            }
        };
        return new C2385361IJf(new C2385351IJe(new C2385391IJi(new InterfaceC2385431IJm<String>(r0) { // from class: X.1IJd
            public final InterfaceC2385431IJm<String> LIZ;

            {
                Intrinsics.checkNotNullParameter(r0, "delegate");
                this.LIZ = r0;
            }

            @Override // X.InterfaceC2385431IJm
            public final void LIZ(final InterfaceC1101530ef6<String> consumer, final InterfaceC2385461IJp context, RequestLevel requestLevel) {
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(requestLevel, "requestLevel");
                String strLJ = C0IF4.LJ(context.LIZJ());
                Intrinsics.checkNotNullExpressionValue(strLJ, "getMD5String(...)");
                final File fileLIZIZ = context.LIZIZ(strLJ);
                if (!fileLIZIZ.exists()) {
                    if (requestLevel == RequestLevel.UntilDiskCache) {
                        context.LIZ("InlineDiskCacheWriteGetProducer onResult null because of request level");
                        consumer.onResult(null);
                        return;
                    } else {
                        context.LIZ("InlineDiskCacheWriteGetProducer call next");
                        this.LIZ.LIZ(new InterfaceC1101530ef6<String>() { // from class: X.0ef5
                            @Override // X.InterfaceC1101530ef6
                            public final void onResult(String str) throws IOException {
                                String str2 = str;
                                if (str2 != null) {
                                    try {
                                        if (!fileLIZIZ.exists()) {
                                            fileLIZIZ.createNewFile();
                                        }
                                        InterfaceC2385461IJp interfaceC2385461IJp = context;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("InlineDiskCacheWriteGetProducer get result = ");
                                        sb.append(str2.length());
                                        interfaceC2385461IJp.LIZ(StringBuilderCache.release(sb));
                                        FilesKt__FileReadWriteKt.writeText$default(fileLIZIZ, str2, null, 2, null);
                                        consumer.onResult(str2);
                                        return;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl1.InlineDiskCacheWriteGetProducer$produceResult$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                        InterfaceC2385461IJp interfaceC2385461IJp2 = context;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("InlineDiskCacheWriteGetProducer get a exception when write = ");
                                        sb2.append(e);
                                        interfaceC2385461IJp2.LIZ(StringBuilderCache.release(sb2));
                                        consumer.onResult(null);
                                        return;
                                    }
                                }
                                context.LIZ("InlineDiskCacheWriteGetProducer get null result");
                                consumer.onResult(null);
                            }
                        }, context, RequestLevel.FullFetch);
                        return;
                    }
                }
                try {
                    context.LIZ("InlineDiskCacheWriteGetProducer onResult");
                    if (fileLIZIZ.length() == 0) {
                        consumer.onResult(null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZIZ);
                    } else {
                        consumer.onResult(FilesKt__FileReadWriteKt.readText$default(fileLIZIZ, null, 1, null));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl1.inl4", "pro17res", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InlineDiskCacheWriteGetProducer get a exception when read = ");
                    sb.append(e);
                    context.LIZ(StringBuilderCache.release(sb));
                    consumer.onResult(null);
                }
            }
        })));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager
    public final String LIZ(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((InterfaceC2385431IJm) this.LIZIZ.getValue()).LIZ(new InterfaceC1101530ef6<String>() { // from class: X.0ef7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1101530ef6
            public final void onResult(String str) {
                objectRef.element = str;
            }
        }, new C2360901HNd(input, this, "getFromMemoryCache"), RequestLevel.UntilMemoryCache);
        return (String) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager
    public final void LIZIZ(String input, String str, final InterfaceC2385471IJq interfaceC2385471IJq) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length() == 0) {
            if (interfaceC2385471IJq != null) {
                interfaceC2385471IJq.onFailed();
                return;
            }
            return;
        }
        ((InterfaceC2385431IJm) this.LIZIZ.getValue()).LIZ(new InterfaceC1101530ef6<String>() { // from class: X.1IJl
            @Override // X.InterfaceC1101530ef6
            public final void onResult(String str2) {
                String str3 = str2;
                if (str3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inline/PhotoInlineManager onResult size = ");
                    sb.append(str3.length());
                    IMLog.i(StringBuilderCache.release(sb));
                    InterfaceC2385471IJq interfaceC2385471IJq2 = interfaceC2385471IJq;
                    if (interfaceC2385471IJq2 != null) {
                        interfaceC2385471IJq2.onSuccess(str3);
                        return;
                    }
                    return;
                }
                InterfaceC2385471IJq interfaceC2385471IJq3 = interfaceC2385471IJq;
                if (interfaceC2385471IJq3 == null) {
                    return;
                }
                interfaceC2385471IJq3.onFailed();
            }
        }, new C2360901HNd(input, this, str), RequestLevel.FullFetch);
    }
}
