package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.AbstractC2339708zQ;
import X.C095Q;
import X.C095V;
import X.C0XAI;
import X.C1178204cT;
import X.C1693090u3E;
import Y.ACListenerS3S0400000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.EntStyle;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.aweme.DanmakuControlStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DanJXVerticalViewPresenter extends AbstractC2339708zQ {
    public final EntStyle b;
    public C095Q c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 206));
    public C0XAI e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.c = null;
        this.e = null;
        super.onUnBind();
    }

    public DanJXVerticalViewPresenter(EntStyle entStyle) {
        this.b = entStyle;
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.e = model;
        Aweme aweme = model.getAweme();
        if (aweme == null) {
            return;
        }
        U(model, aweme);
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS3S0400000_4(view, aweme, this, model, 2));
    }

    @Override // X.AbstractC2339708zQ
    public final void observeVM(Fragment fragment) {
        NextLiveData<Unit> nextLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C095V c095v = (C095V) this.d.getValue();
        if (c095v != null && (nextLiveData = c095v.a) != null) {
            nextLiveData.observe(fragment, new C1178204cT(new ALambdaS888S0100000_4(this, CameraPositionSearchWaitTime.DEFAULT)));
        }
    }

    public final void U(C0XAI c0xai, Aweme aweme) {
        String str;
        Query queryFind = getQuery().find(R.id.nwa);
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        c0xai.getEventType();
        if (iDanmakuServiceLIZ.v0(aweme)) {
            DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
            if (danmakuControlStruct != null && danmakuControlStruct.isPostDenied) {
                str = "该视频设置了弹幕权限";
            } else if (this.b == EntStyle.Vertical_JX1) {
                str = "发一条友好的弹幕吧";
            } else {
                str = "发条弹幕吧";
            }
        } else if (C1693090u3E.LJII(aweme)) {
            str = "当前不支持弹幕功能";
        } else {
            str = "该视频不支持弹幕";
        }
        queryFind.text(str);
    }
}
