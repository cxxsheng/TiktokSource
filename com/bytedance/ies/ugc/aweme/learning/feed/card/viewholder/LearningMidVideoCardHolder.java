package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder;

import O.O;
import X.AbstractC20184013rX;
import X.C0VSS;
import X.C1031900cqn;
import X.C1075160dyZ;
import X.C1305604x1;
import X.C14KB;
import X.C16EP;
import X.C19257710Fo;
import X.C19258010Fr;
import X.C19258310Fu;
import X.C1AI0;
import X.C1AIM;
import X.C1AIS;
import X.C1AIU;
import X.C1AIW;
import X.C1AIX;
import X.C20182413rH;
import X.C207520162h;
import X.C2227308hI;
import X.InterfaceC20176413qJ;
import X.InterfaceC20184413rb;
import X.InterfaceC882380Ycj;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS75S0100000_38;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.feed.card.view.LearningSimpleVideoView;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningMidVideoCardHolder extends LearningBaseCardHolder implements InterfaceC20184413rb {
    public final AObjectS182S0100000_46 A;
    public final C1AIW B;
    public final Lazy C;
    public final Lazy D;
    public final AObjectS182S0100000_46 E;
    public final AObjectS182S0100000_46 F;
    public final C1AIM G;
    public final PublishSubject<Object> H;
    public final Lazy n;
    public final ImageView o;
    public final ImageView p;
    public final DuxTextView q;
    public final ImageView r;
    public final DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final SmartImageView f7727t;
    public final DuxTextView u;
    public AppCompatTextView v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean l2() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean m2() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean o2() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final void onCellShow() {
    }

    public final AbstractC20184013rX q2() {
        return r2().getDataProvider();
    }

    public final LearningSimpleVideoView r2() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LearningSimpleVideoView) value;
    }

    @Override // X.InterfaceC20184413rb
    public final boolean getMute() {
        Boolean value = j2().f.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder, X.AbstractC2180911AGw
    public final void onUnbind() {
        super.onUnbind();
        q2().LJI((InterfaceC20176413qJ) this.y.getValue());
        q2().LJI((C20182413rH) this.z.getValue());
        j2().b.removeObserver(this.A);
        this.h.getFragment().getLifecycle().removeObserver(this.G);
        ((C19257710Fo) this.C.getValue()).a.removeObserver((Observer) this.D.getValue());
        j2().h.removeObserver(this.E);
        j2().e.removeObserver(this.F);
    }

    public final void s2() {
        Aweme aweme = this.c;
        if (aweme == null) {
            return;
        }
        AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.05OX
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.s2();
            }
        };
        if (!AccountProxyService.userService().isLogin()) {
            Context context = this.b;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aweme.getAid());
            c0vss.LIZ.putString("log_pb", C14KB.LIZIZ(null, aweme.getAid()));
            AccountProxyService.showLogin(context, "book_detail", "click_like", c0vss.LIZ, onLoginCallback);
            return;
        }
        if (aweme.getUserDigg() == 0) {
            if (aweme.isCanPlay() && !aweme.isDelete()) {
                if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                    DmtToast.makeNeutralToast(this.b, R.string.__res_0x7f116c94).show();
                    return;
                } else {
                    t2(true);
                    p2(aweme, true);
                    return;
                }
            }
            DmtToast.makeNeutralToast(this.b, R.string.__res_0x7f115056).show();
            return;
        }
        t2(false);
        p2(aweme, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder, X.AbstractC2180911AGw
    public final void h2() {
        UrlModel cover;
        boolean zBooleanValue;
        String str;
        String uid;
        UrlModel avatarThumb;
        User author;
        Long lValueOf;
        String strLIZ;
        String nickname;
        User author2;
        AwemeStatistics statistics;
        User author3;
        Video video;
        super.h2();
        j2().b.observe(this.h.getFragment().getViewLifecycleOwner(), this.A);
        Aweme aweme = this.c;
        Long lValueOf2 = null;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        ScaleType scaleType = ScaleType.CENTER_CROP;
        lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
        lightenImageRequestBuilderLoad.intoImageView(this.o);
        lightenImageRequestBuilderLoad.display();
        j2().f.observe(this.h.getFragment().getViewLifecycleOwner(), new C1305604x1(new ALambdaS922S0100000_38(this, 56)));
        Aweme aweme2 = this.c;
        q2().LIZIZ(this.y.getValue());
        LearningSimpleVideoView learningSimpleVideoViewR2 = r2();
        learningSimpleVideoViewR2.setAweme(aweme2);
        learningSimpleVideoViewR2.getPlayVideoHelper().LJIILIIL(aweme2);
        learningSimpleVideoViewR2.getDataProvider().LJIIIIZZ(0);
        ((C1AIU) this.w.getValue()).LIZ(r2(), this.B);
        Object playMob = this.z.getValue();
        Intrinsics.checkNotNullParameter(playMob, "playMob");
        r2().setPlayControl(this);
        C1AIS c1ais = q2().LJFF;
        if (c1ais != null) {
            c1ais.LJLJLLL(0L);
        }
        q2().LIZIZ(this.z.getValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, new ACListenerS57S0100000_20(this, 49));
        Boolean value = j2().f.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        u2(zBooleanValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS82S0100000_46(this, 0));
        j2().h.observe(this.h.getFragment().getViewLifecycleOwner(), this.E);
        j2().e.observe(this.h.getFragment().getViewLifecycleOwner(), this.F);
        DuxTextView duxTextView = this.q;
        Aweme aweme3 = this.c;
        if (aweme3 != null) {
            str = aweme3.simpleDesc;
        } else {
            str = null;
        }
        duxTextView.setText(str);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        Aweme aweme4 = this.c;
        if (aweme4 != null && (author3 = aweme4.getAuthor()) != null) {
            uid = author3.getUid();
        } else {
            uid = null;
        }
        if (iAccountUserServiceUserService.isMe(uid)) {
            avatarThumb = AccountProxyService.userService().getCurUser().getAvatarThumb();
        } else {
            Aweme aweme5 = this.c;
            if (aweme5 != null && (author = aweme5.getAuthor()) != null) {
                avatarThumb = author.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(avatarThumb));
        lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType);
        lightenImageRequestBuilderLoad2.intoImageView(this.r);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad2.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad2.display();
        this.v = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ol_);
        Aweme aweme6 = this.c;
        if (aweme6 != null && (statistics = aweme6.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getPlayCount());
        } else {
            lValueOf = null;
        }
        String strLJFF = CommonUtilsKt.LJFF(lValueOf, AFLambdaS344S0000000_46.get$arr$(27));
        Aweme aweme7 = this.c;
        if (aweme7 != null) {
            long createTime = aweme7.getCreateTime();
            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            strLIZ = C207520162h.LIZ(createTime * 1000, currentActivity);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "formatCommentCreateTimeDesc(...)");
        } else {
            strLIZ = null;
        }
        String strC = O.C(" · ", strLJFF, "次观看 · ", strLIZ);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strC);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0X1D
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.itemView.performClick();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0161823"));
                ds.setUnderlineText(false);
            }
        }, 0, strC.length(), 17);
        AppCompatTextView appCompatTextView = this.v;
        if (appCompatTextView != null) {
            appCompatTextView.setText(spannableStringBuilder);
        }
        DuxTextView duxTextView2 = this.s;
        Aweme aweme8 = this.c;
        if (aweme8 != null && (author2 = aweme8.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        duxTextView2.setText(nickname);
        Aweme aweme9 = this.c;
        if (aweme9 != null) {
            SmartImageView likeView = this.f7727t;
            Intrinsics.checkNotNullExpressionValue(likeView, "likeView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(likeView, new ACListenerS16S0200000_2(likeView, this, 225));
            DuxTextView duxTextView3 = this.u;
            AwemeStatistics statistics2 = aweme9.getStatistics();
            if (statistics2 != null) {
                lValueOf2 = Long.valueOf(statistics2.getDiggCount());
            }
            duxTextView3.setText(CommonUtilsKt.LJFF(lValueOf2, AFLambdaS324S0000000_26.get$arr$(15)));
            this.f7727t.setVisibility(0);
            t2(C19258010Fr.LIZ(aweme9));
        }
        ACListenerS75S0100000_38 aCListenerS75S0100000_38 = new ACListenerS75S0100000_38(this, 1);
        ImageView imageView = this.r;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, aCListenerS75S0100000_38);
        }
        DuxTextView duxTextView4 = this.s;
        if (duxTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, aCListenerS75S0100000_38);
        }
        this.h.getFragment().getLifecycle().addObserver(this.G);
        ((C19257710Fo) this.C.getValue()).a.observe(this.h.getFragment().getViewLifecycleOwner(), (Observer) this.D.getValue());
        Aweme aweme10 = this.c;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        new C1031900cqn(this.d, this.b, itemView, aweme10).LIZ();
    }

    @Override // X.InterfaceC20184413rb
    public final long Y0(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Long l = (Long) ((LinkedHashMap) j2().j).get(aid);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void t2(boolean z) {
        AwemeStatistics statistics;
        this.f7727t.setSelected(z);
        Aweme aweme = this.c;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            this.u.setText(CommonUtilsKt.LJFF(Long.valueOf(statistics.getDiggCount()), AFLambdaS324S0000000_26.get$arr$(16)));
        }
    }

    public final void u2(boolean z) {
        Drawable drawable;
        if (z) {
            drawable = ContextCompat.getDrawable(this.b, R.drawable.__res_0x7f0841c8);
        } else {
            drawable = ContextCompat.getDrawable(this.b, R.drawable.__res_0x7f0841cc);
        }
        this.p.setImageDrawable(drawable);
        r2().muteVideo(z);
        r2().setMute(z);
    }

    public final void p2(Aweme aweme, boolean z) {
        C19257710Fo.Yk1((C19257710Fo) this.C.getValue(), aweme, C16EP.LIZ("book_detail"));
        C19258310Fu c19258310Fu = new C19258310Fu(LearningScene.ID.LEARNING);
        c19258310Fu.LIZJ = "homepage_learn";
        c19258310Fu.LIZLLL = 31;
        LearningScene learningSceneLIZ = c19258310Fu.LIZ();
        String authorUid = aweme.getAuthorUid();
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        LearningMob.LIZLLL(learningSceneLIZ, aweme, z, "big_card", authorUid, GeckoXAdapter.INVALID_BUCKET_ID, c1ai0.getRouteParams().b, c1ai0.getRouteParams().c, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.1AIM] */
    public LearningMidVideoCardHolder(View view, C1AIX vhContext, InterfaceC882380Ycj scrollPlayPage) {
        super(view, vhContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(scrollPlayPage, "scrollPlayPage");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(view, this, 1));
        scrollPlayPage.de().LJ();
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oli);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oml);
        this.q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1i0_res_0x7f0ab328);
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ol8);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ol__res_0x7f0a61b6);
        this.f7727t = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ol9);
        this.u = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ol__res_0x7f0a61b4);
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(scrollPlayPage, 65));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(28));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 27));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 66));
        this.A = new AObjectS182S0100000_46(this, 9);
        this.B = new C1AIW();
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(vhContext, 35));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 34));
        this.E = new AObjectS182S0100000_46(this, 8);
        this.F = new AObjectS182S0100000_46(this, 10);
        this.G = new ByteXGenericLifecycleObserver() { // from class: X.1AIM
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    contextPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void contextPause() {
                C1AIS c1ais = ((C1AIU) this.a.w.getValue()).LIZIZ;
                if (c1ais == null) {
                    return;
                }
                c1ais.LJIIIIZZ();
                this.a.H.onNext(new Object());
            }
        };
        PublishSubject<Object> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.H = publishSubjectCreate;
        Observable<Object> observableDelay = publishSubjectCreate.delay(60L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(...)");
        Disposable disposableLJIIIIZZ = CommonUtilsKt.LJIIIIZZ(CommonUtilsKt.LJIJ(observableDelay), new ALambdaS904S0100000_20(this, 87));
        Intrinsics.checkNotNullParameter(disposableLJIIIIZZ, "<this>");
        C1075160dyZ c1075160dyZ = this.a;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposableLJIIIIZZ);
    }
}
