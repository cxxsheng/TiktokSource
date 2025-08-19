package com.ss.android.ugc.aweme.comment.widgets.header;

import X.C1007470cDO;
import X.C16EO;
import X.C1972707hK;
import X.C19L0;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.comment.experiment.CommentHeaderLogImprSettings;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class AbsCommentHeaderView implements View.OnClickListener {
    public final Context a;
    public final ViewGroup b;
    public final InterfaceC1057970dWq c;
    public final Lazy d;
    public Aweme e;
    public VideoCommentPageParam f;
    public String g;
    public String h;
    public final Lazy i;

    public Map<String, String> LIZ() {
        return null;
    }

    public abstract void LIZIZ();

    public abstract int LJIIIIZZ();

    public abstract TopBarBusinessType LJIIJ();

    public void LJIILJJIL() {
    }

    public abstract boolean LJIILL(View view);

    public void LJIILLIIL() {
    }

    public void LJIIZILJ() {
    }

    public final boolean LJIIL() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final Aweme LIZLLL() {
        Aweme aweme = this.e;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final C19L0 LJ() {
        return (C19L0) this.i.getValue();
    }

    public View LJFF() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final String LJI() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
        return null;
    }

    public final String LJII() {
        String str = this.g;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventType");
        return null;
    }

    public final VideoCommentPageParam LJIIIZ() {
        VideoCommentPageParam videoCommentPageParam = this.f;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    public void LJIJ() {
        if (LJFF().getVisibility() == 0) {
            LJIILIIL();
        }
    }

    public void LJIIJJI() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.addView(LJFF());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJFF(), this);
    }

    public final void LJIILIIL() {
        int iIntValue;
        Integer type;
        if (LJIIJ() != TopBarBusinessType.NONE) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("business_type", LJIIJ().getType());
            c1007470cDO.LJFF("group_id", LIZLLL().getAid());
            AnchorInfo anchorInfo = LIZLLL().getAnchorInfo();
            if (anchorInfo != null && (type = anchorInfo.getType()) != null) {
                iIntValue = type.intValue();
            } else {
                iIntValue = -1;
            }
            c1007470cDO.LIZ(iIntValue, "anchor_type_real");
            Map<String, String> mapLIZ = LIZ();
            if (mapLIZ != null) {
                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                    c1007470cDO.LIZLLL(entry.getKey(), entry.getValue());
                }
            }
            c1007470cDO.LJFF("enter_from", LJI());
            if (((Boolean) CommentHeaderLogImprSettings.LIZ.getValue()).booleanValue()) {
                c1007470cDO.LIZLLL("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(LIZLLL())));
                c1007470cDO.LIZLLL("impr_id", LJIIIZ().getRequestId());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_header_area_show", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView", "com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView", "logAreaShow", "()V", "0");
        }
    }

    public final void LJIJJ(int i) {
        LJFF().setVisibility(i);
    }

    public final <T extends View> T LIZJ(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF(), i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public static void LJIJI(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            view.setVisibility(8);
        }
    }

    public static void LJIJJLI(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            view.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (view == null) {
            return;
        }
        InterfaceC1057970dWq interfaceC1057970dWq = this.c;
        if ((interfaceC1057970dWq == null || !interfaceC1057970dWq.LIZIZ(view)) && LJIILL(view) && LJIIJ() != TopBarBusinessType.NONE) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("business_type", LJIIJ().getType());
            c1007470cDO.LJFF("group_id", LIZLLL().getAid());
            c1007470cDO.LJFF("enter_from", LJI());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_header_area_click", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView", "com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView", "logAreaClick", "()V", "0");
        }
    }

    public final void LJIL(VideoCommentPageParam params, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e = aweme;
        String eventType = params.getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        this.g = eventType;
        this.f = params;
        String enterFrom = params.getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        this.h = str;
        LIZIZ();
        if (LJFF().getVisibility() == 0) {
            LJIILIIL();
        }
    }

    public AbsCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = viewGroup;
        this.c = interfaceC1057970dWq;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 404));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(226));
        LJIIJJI();
    }
}
