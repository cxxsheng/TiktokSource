package com.ss.android.ugc.aweme.mid;

import X.AbstractC550300LbN;
import X.C0XNL;
import X.C1007910cE6;
import X.C1318760kJT;
import X.C16EO;
import X.InterfaceC550250LbI;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.SelectUGBarInfo;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class JxAppBottomView extends AbstractC550300LbN implements View.OnClickListener {
    public final View q;
    public int r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f11240t;
    public BulletContainerView u;
    public final C1007910cE6 v;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIL() {
    }

    @Override // X.AbstractC550300LbN
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJI() {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        String desc;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JxAppBottomView.onDestroyView: desc=");
        Aweme aweme = this.a;
        String nickname = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" author=");
        Aweme aweme2 = this.a;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append("  ");
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        String desc;
        String nickname;
        String searchKeyword;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JxAppBottomView.onShow: desc=");
        Aweme aweme = this.a;
        String aid = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" author=");
        Aweme aweme2 = this.a;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" mFeedParam?.searchKeyword=");
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            searchKeyword = feedParam.getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        sb.append(searchKeyword);
        sb.append(" aweme?.aid=");
        Aweme aweme3 = this.a;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJLI(int i) {
        this.n = i;
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        if (view == null) {
            return;
        }
        this.k = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.igm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.u = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIFFI(this, view);
        } else {
            OperateMonitor.onClick(view, JxAppBottomView.class.getName());
            LJJIFFI(this, view);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        Aweme aweme;
        SelectUGBarInfo selectUGBarInfo;
        String str;
        Fragment fragment;
        LifecycleCoroutineScope lifecycleScope;
        LJI(videoItemParams);
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (selectUGBarInfo = aweme.selectUgBar) == null || (str = selectUGBarInfo.schema) == null || (fragment = this.f) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new JxAppBottomView$bind$1(this, str, videoItemParams, null), 3, null);
    }

    public final Map<String, Object> LJJII(Aweme aweme) {
        String eventType;
        boolean zIsLike;
        boolean zIsCollected;
        SelectUGBarInfo selectUGBarInfo;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FeedParam feedParam = this.o;
        String str2 = "";
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        String strLIZIZ = C16EO.LIZIZ(aweme);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
        linkedHashMap.put("item_id", strLIZIZ);
        String strLIZJ = C16EO.LIZJ(aweme);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getAuthorId(...)");
        linkedHashMap.put("author_id", strLIZJ);
        BulletContainerView bulletContainerView = this.u;
        BulletContainerView bulletContainerView2 = null;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        linkedHashMap.put("width", Integer.valueOf(bulletContainerView.getWidth()));
        BulletContainerView bulletContainerView3 = this.u;
        if (bulletContainerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        } else {
            bulletContainerView2 = bulletContainerView3;
        }
        linkedHashMap.put("height", Integer.valueOf(bulletContainerView2.getHeight()));
        linkedHashMap.put("duration", Integer.valueOf(this.r));
        Boolean bool = this.s;
        boolean z = false;
        if (bool != null) {
            zIsLike = bool.booleanValue();
        } else if (aweme != null) {
            zIsLike = aweme.isLike();
        } else {
            zIsLike = false;
        }
        linkedHashMap.put("like", Boolean.valueOf(zIsLike));
        Boolean bool2 = this.f11240t;
        if (bool2 != null) {
            zIsCollected = bool2.booleanValue();
        } else if (aweme != null) {
            zIsCollected = aweme.isCollected();
        } else {
            zIsCollected = false;
        }
        linkedHashMap.put("favorite", Boolean.valueOf(zIsCollected));
        if (aweme != null && (selectUGBarInfo = aweme.selectUgBar) != null && (str = selectUGBarInfo.lynxExtra) != null) {
            str2 = str;
        }
        linkedHashMap.put("lynx_extra", str2);
        View view = this.q;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        }
        linkedHashMap.put("is_showing", Boolean.valueOf(z));
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0cE6] */
    public JxAppBottomView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.q = view;
        this.v = new IBulletLifeCycle() { // from class: X.0cE6
            public ILynxClientDelegate a = new ILynxClientDelegate.Base() { // from class: X.0cE7
            };

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewCreate() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewRelease() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onClose() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onOpen() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final ILynxClientDelegate getLynxClient() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
                this.a = iLynxClientDelegate;
            }
        };
    }

    public final void LJJIII(Aweme aweme, String str) {
        if (aweme != null && str != null) {
            BulletContainerView bulletContainerView = this.u;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView = null;
            }
            IKitViewService kitView = bulletContainerView.getKitView();
            if (kitView != null) {
                kitView.updateData(LJJII(aweme));
            }
        }
    }

    public static void LJJIFFI(JxAppBottomView jxAppBottomView, View view) {
        String desc;
        String nickname;
        User author;
        jxAppBottomView.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JxAppBottomView.onClick: desc=");
        Aweme aweme = jxAppBottomView.a;
        String simpleName = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" author=");
        Aweme aweme2 = jxAppBottomView.a;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  ");
        StringBuilderCache.release(sb);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(jxAppBottomView.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mid.JxAppBottomView", "com_ss_android_ugc_aweme_mid_JxAppBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
        super.LJIJJ(i, f, i2);
    }
}
