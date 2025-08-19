package com.bytedance.ies.xelement.audiott.transform;

import X.C2349571GrQ;
import X.C2349591GrS;
import android.content.Context;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS359S0300000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ResourceLoaderTTTransformer extends C2349591GrS {
    public final Context LIZIZ;
    public final IXResourceLoader<XResourceLoadInfo> LIZJ;

    @Override // X.C2349581GrR, com.bytedance.ies.xelement.audiott.transform.ITransformer
    public final /* bridge */ /* synthetic */ void LIZ(XAudioSrc xAudioSrc, Function1 function1) {
        LIZ(xAudioSrc, function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceLoaderTTTransformer(Context context, IXResourceLoader<XResourceLoadInfo> iXResourceLoader) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        this.LIZJ = iXResourceLoader;
    }

    @Override // X.C2349591GrS, X.C2349581GrR
    /* renamed from: LIZIZ */
    public final void LIZ(XAudioSrc xAudioSrc, Function1<? super C2349571GrQ, Unit> function1) {
        String playUrl;
        String playUrl2 = null;
        if (xAudioSrc != null && (playUrl = xAudioSrc.getPlayUrl()) != null && playUrl.length() != 0) {
            IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.LIZJ;
            if (iXResourceLoader == null) {
                super.LIZ(xAudioSrc, function1);
                return;
            }
            if (xAudioSrc != null) {
                playUrl2 = xAudioSrc.getPlayUrl();
            }
            Intrinsics.checkNotNull(playUrl2);
            iXResourceLoader.loadResource(playUrl2, new ALambdaS273S0300000_51(this, (ResourceLoaderTTTransformer) xAudioSrc, (XAudioSrc) function1, (Function1<? super C2349571GrQ, Unit>) 5), new ALambdaS359S0300000_51(this, (ResourceLoaderTTTransformer) xAudioSrc, (XAudioSrc) function1, (Function1<? super C2349571GrQ, Unit>) 2));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin=");
        sb.append(xAudioSrc);
        sb.append(", origin.playUrl=");
        if (xAudioSrc != null) {
            playUrl2 = xAudioSrc.getPlayUrl();
        }
        sb.append(playUrl2);
        StringBuilderCache.release(sb);
        if (xAudioSrc != null && xAudioSrc.getPlayModel() != null) {
            function1.invoke(new C2349571GrQ(null, null, null, null, xAudioSrc.getPlayModel(), 15));
        }
    }
}
