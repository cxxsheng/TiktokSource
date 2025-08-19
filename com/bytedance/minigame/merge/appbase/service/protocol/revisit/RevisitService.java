package com.bytedance.minigame.merge.appbase.service.protocol.revisit;

import android.content.Context;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class RevisitService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public boolean isShow;
    public String sPreloadImage;

    public static final class Companion {
    }

    public abstract void preload(Context context);

    public abstract Chain<String> showRevisitGuide();

    public final String getSPreloadImage() {
        return this.sPreloadImage;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public final void setSPreloadImage(String str) {
        this.sPreloadImage = str;
    }

    public final void setShow(boolean z) {
        this.isShow = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevisitService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
