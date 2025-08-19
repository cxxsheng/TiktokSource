package com.bytedance.ies.xelement.defaultimpl.player.impl;

import X.C2349611GrU;
import X.C2349621GrV;
import X.C2349701Grd;
import X.InterfaceC2200501AxZ;
import android.content.Context;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS359S0300000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ResourceLoaderPlayableTransformer extends C2349621GrV {
    public final Context context;
    public final IXResourceLoader<XResourceLoadInfo> resourceLoader;

    @Override // X.C2349621GrV, X.C2200511Axa, com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer
    public /* bridge */ /* synthetic */ void transformAsync(InterfaceC2200501AxZ interfaceC2200501AxZ, Function1<? super C2349611GrU, Unit> function1) {
        transformAsync(interfaceC2200501AxZ, function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceLoaderPlayableTransformer(Context context, IXResourceLoader<XResourceLoadInfo> iXResourceLoader) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.resourceLoader = iXResourceLoader;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.C2349621GrV, X.C2200511Axa
    public void transformAsync(InterfaceC2200501AxZ interfaceC2200501AxZ, Function1<? super C2349611GrU, Unit> function1) {
        String playUrl;
        if (interfaceC2200501AxZ != null && interfaceC2200501AxZ.getPlayUrl().length() != 0) {
            IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.resourceLoader;
            if (iXResourceLoader == null) {
                super.transformAsync(interfaceC2200501AxZ, function1);
                return;
            } else {
                iXResourceLoader.loadResource(interfaceC2200501AxZ.getPlayUrl(), new ALambdaS273S0300000_51(this, (ResourceLoaderPlayableTransformer) interfaceC2200501AxZ, (InterfaceC2200501AxZ) function1, (Function1<? super C2349611GrU, Unit>) 6), new ALambdaS359S0300000_51(this, (ResourceLoaderPlayableTransformer) interfaceC2200501AxZ, (InterfaceC2200501AxZ) function1, (Function1<? super C2349611GrU, Unit>) 3));
                return;
            }
        }
        String tag = getTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin=");
        sb.append(interfaceC2200501AxZ);
        sb.append(", origin.playUrl=");
        if (interfaceC2200501AxZ != null) {
            playUrl = interfaceC2200501AxZ.getPlayUrl();
        } else {
            playUrl = null;
        }
        sb.append(playUrl);
        StringBuilderCache.release(sb);
        C2349701Grd.LIZ(tag);
    }
}
