package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C21577819Px;
import X.C939140aRB;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedBottomVSBarModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomVSBarModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_AND_GUEST_STATE;
    }

    public FeedBottomVSBarModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.SHOW.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C939140aRB();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 40.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6  */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme r8, com.ss.android.ugc.aweme.feed.model.VideoItemParams r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "homepage_hot"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            r6 = 8
            if (r0 != 0) goto L51
            java.lang.String r0 = "collection_video"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 != 0) goto L51
            java.lang.String r0 = "personal_homepage"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 != 0) goto L51
            java.lang.String r0 = "homepage_follow"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 != 0) goto L51
            java.lang.String r0 = "others_homepage"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 != 0) goto L51
            java.lang.String r0 = "general_search"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 != 0) goto L51
            java.lang.String r0 = "challenge"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 != 0) goto L51
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 == 0) goto Lce
        L51:
            com.ss.ugc.aweme.VSBarStruct r0 = r8.getVsBar()
            if (r0 == 0) goto Lce
            int r0 = r8.shouldVsBarShow
            r5 = 2
            if (r0 != 0) goto Lb9
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.Exception -> Laa
            com.google.gson.Gson r3 = r0.getGson()     // Catch: java.lang.Exception -> Laa
            com.ss.ugc.aweme.VSBarStruct r0 = r8.getVsBar()     // Catch: java.lang.Exception -> Laa
            r1 = 0
            if (r0 == 0) goto L8a
            java.lang.String r2 = r0.content     // Catch: java.lang.Exception -> Laa
        L6d:
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem> r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem.class
            java.lang.Object r2 = r3.fromJson(r2, r0)     // Catch: java.lang.Exception -> Laa
            com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem r2 = (com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem) r2     // Catch: java.lang.Exception -> Laa
            if (r2 == 0) goto La6
            int r0 = r2.type     // Catch: java.lang.Exception -> Laa
            if (r0 != r5) goto L95
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r2.room     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto L83
            com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo r1 = r0.getEpisodeExtra()     // Catch: java.lang.Exception -> Laa
        L83:
            boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto La6
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo) r1     // Catch: java.lang.Exception -> Laa
            goto L8c
        L8a:
            r2 = r1
            goto L6d
        L8c:
            if (r1 == 0) goto La6
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSBar r0 = r1.vsBar     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto La6
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSItemBar r0 = r0.itemBar     // Catch: java.lang.Exception -> Laa
            goto La2
        L95:
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = r2.episode     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto La6
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSBar r0 = r0.vsBar     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto La6
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSItemBar r0 = r0.itemBar     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto La6
            goto La4
        La2:
            if (r0 == 0) goto La6
        La4:
            r0 = 2
            goto La7
        La6:
            r0 = 1
        La7:
            r8.shouldVsBarShow = r0     // Catch: java.lang.Exception -> Laa
            goto Lb9
        Laa:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.uim.FeedBottomVSBarModule$Companion"
            java.lang.String r2 = "isvsdeno"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r4.getMessage()
        Lb9:
            int r0 = r8.shouldVsBarShow
            if (r0 != r5) goto Lce
            r6 = 0
            X.0th4 r2 = new X.0th4
            java.lang.String r1 = r7.LJJII()
            int r0 = r7.priority()
            r2.<init>(r1, r7, r0)
            r9.LJLLLLLL(r2)
        Lce:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomVSBarModule.LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):int");
    }
}
