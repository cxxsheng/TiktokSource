package com.ss.android.ugc.aweme.image_template.widget;

import X.C1331070kdK;
import X.C1342040kv1;
import X.InterfaceC1342270kvO;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DefaultImageTemplateRecordWidget implements InterfaceC1342270kvO {
    public final Context a;
    public final Function1<View, Unit> b;
    public final Lazy c;
    public ViewGroup d;

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        this.d = container;
        if (container instanceof RelativeLayout) {
            ((C1331070kdK) this.c.getValue()).LIZIZ((RelativeLayout) container, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.yy3), new DebounceOnClickListener() { // from class: X.0kvV
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    if (view != null) {
                        this.a.b.invoke(view);
                    }
                }
            });
            return;
        }
        throw new IllegalStateException("[DefaultCreateMovieButtonWidget]:the ViewGroup needed to be instance of RelativeLayout");
    }

    @Override // X.InterfaceC1342270kvO
    public final void render(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.c.getValue() instanceof C1331070kdK) {
            C1331070kdK c1331070kdK = (C1331070kdK) this.c.getValue();
            String string = this.a.getString(R.string.__res_0x7f11820f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1331070kdK.LJI(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultImageTemplateRecordWidget(Context context, Function1<? super View, Unit> onClicked) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.a = context;
        this.b = onClicked;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 362));
    }
}
