package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.privacypermission;

import X.AbstractC1078480e3v;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.privacy.service.PermissionUsageScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class Story2FeedPrivacyPermissionModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedPrivacyPermissionModule";
    }

    public Story2FeedPrivacyPermissionModule() {
        super(R.id.y88);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC1078480e3v() { // from class: X.0tYm
            @Override // X.AbstractC1078480e3v
            public final boolean W() {
                return true;
            }

            public final void X() {
                String string = "";
                if (C1667410tNo.LJFF(this.j)) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    String textForScene = privacyPermissionService.LJIILJJIL().getTextForScene(PermissionUsageScene.STORY_FLOW, new C777270UUg(this.j, null), null);
                    if (textForScene != null) {
                        string = textForScene;
                    }
                    if (TextUtils.isEmpty(string) && privacyPermissionService.LJFF(this.j) && AccountProxyService.userService().getCurUser().isSecret()) {
                        string = getQContext().context().getString(R.string.__res_0x7f112e5e);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                if (!TextUtils.isEmpty(string)) {
                    getQuery().find(R.id._20c_res_0x7f0abc33).visibility(0);
                    getQuery().find(R.id._20c_res_0x7f0abc33).text(string);
                } else {
                    getQuery().find(R.id._20c_res_0x7f0abc33).visibility(8);
                }
            }

            @Override // X.AbstractC1078480e3v
            public final void T(C1078470e3u c1078470e3u) {
                super.T(c1078470e3u);
                X();
            }

            @Override // X.AbstractC1078480e3v
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._20c_res_0x7f0abc33);
            }

            @Subscribe
            public final void onPrivateModelEvent(C1672530tW4 event) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPrivateModelEvent ");
                sb.append(event.LIZIZ.getAid());
                ALog.d("Story2FeedPrivacyPermissionPresenter", StringBuilderCache.release(sb));
                Aweme aweme2 = event.LIZIZ;
                if (aweme2 == null || (aweme = this.j) == null || !Intrinsics.areEqual(aweme2.getAid(), aweme.getAid())) {
                    return;
                }
                X();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d10ea);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
