package kotlin.jvm.internal;

import X.C1722330uoO;
import X.C1729700v0H;
import X.C817760Vvn;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.aweme.feed.sharedalbum.SharedAlbumFeedPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ALambdaS35S2100000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S2100000_13 aLambdaS35S2100000_13, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            final String strLJIILL = C1729700v0H.LJIILL(iMUser, true, "member.name", aLambdaS35S2100000_13.s0);
            final String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111266);
            final SharedAlbumFeedPresenter sharedAlbumFeedPresenter = (SharedAlbumFeedPresenter) aLambdaS35S2100000_13.l2;
            DuxTextView duxTextView = sharedAlbumFeedPresenter.e;
            if (duxTextView != null) {
                final String str = aLambdaS35S2100000_13.s1;
                TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.0LmF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxTextView duxTextView2 = sharedAlbumFeedPresenter.e;
                        if (duxTextView2 == null) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(strLJIILL);
                        sb.append(strLJFF);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
                        DuxTextView duxTextView3 = sharedAlbumFeedPresenter.e;
                        Intrinsics.checkNotNull(duxTextView3);
                        TextPaint paint = duxTextView3.getPaint();
                        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                        DuxTextView duxTextView4 = sharedAlbumFeedPresenter.e;
                        Intrinsics.checkNotNull(duxTextView4);
                        int width = duxTextView4.getWidth();
                        int length = strLJFF.length();
                        DuxTextView duxTextView5 = sharedAlbumFeedPresenter.e;
                        Intrinsics.checkNotNull(duxTextView5);
                        duxTextView2.setText(C21594819Wl.LIZIZ(spannableStringBuilder, paint, width, 1, length, (int) duxTextView5.getPaint().measureText(strLJFF)));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S2100000_13 aLambdaS35S2100000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(true, aLambdaS35S2100000_13.s0, aLambdaS35S2100000_13.s1, Integer.valueOf(C1722330uoO.LJFF(((StoryGroupPFPMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getContext(), ((StoryGroupPFPMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getSessionInfo())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S2100000_13 aLambdaS35S2100000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(true, aLambdaS35S2100000_13.s0, aLambdaS35S2100000_13.s1, Integer.valueOf(C1722330uoO.LJFF(((StoryGroupPFPMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getContext(), ((StoryGroupPFPMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getSessionInfo())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS35S2100000_13 aLambdaS35S2100000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(true, aLambdaS35S2100000_13.s0, aLambdaS35S2100000_13.s1, Integer.valueOf(C1722330uoO.LJFF(((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getContext(), ((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getSessionInfo())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS35S2100000_13 aLambdaS35S2100000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(true, aLambdaS35S2100000_13.s0, aLambdaS35S2100000_13.s1, Integer.valueOf(C1722330uoO.LJFF(((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getContext(), ((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS35S2100000_13.l2).getSessionInfo())));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS35S2100000_13 r9, java.lang.Object r10) {
        /*
            com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState r10 = (com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState) r10
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r4 = "livesdk_live_replay_compilation_entrance"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "user_id"
            java.lang.String r0 = r10.getUid()
            r3.appendParam(r1, r0)
            java.lang.String r1 = r9.s1
            r2 = 0
            if (r1 == 0) goto L62
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.author
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getUid()
        L27:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L62
            java.lang.String r1 = "1"
        L2f:
            java.lang.String r0 = "is_anchor"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "action_type"
            java.lang.String r0 = r9.s0
            r3.appendParam(r1, r0)
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.author
            if (r0 == 0) goto L47
            java.lang.String r2 = r0.getUid()
        L47:
            java.lang.String r0 = "to_user_id"
            r3.appendParam(r0, r2)
            java.util.Map r5 = r3.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel"
            java.lang.String r7 = "com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel$mobPlaybackEntrance$1"
            java.lang.String r8 = "invoke"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/profile/viewmodel/MediaMixListState;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L60:
            r0 = r2
            goto L27
        L62:
            java.lang.String r1 = "0"
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS35S2100000_13.invoke$6(kotlin.jvm.internal.ALambdaS35S2100000_13, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS35S2100000_13 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditInfoResponse r8 = (com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditInfoResponse) r8
            java.lang.Object r2 = r7.l2
            com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel r2 = (com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel) r2
            java.util.List r1 = r8.getData()
            r0 = 0
            r2.jl1(r1, r0)
            java.lang.String r1 = r7.s1
            java.lang.String r0 = "streak_pet_elf_widget_22"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L75
            java.util.List r0 = r8.getData()
            r3 = 0
            if (r0 == 0) goto L73
            java.lang.String r2 = r7.s0
            java.util.Iterator r1 = r0.iterator()
        L25:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r6 = r1.next()
            r0 = r6
            X.0LcH r0 = (X.C550860LcH) r0
            java.lang.String r0 = r0.LIZIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L25
        L3c:
            X.0LcH r6 = (X.C550860LcH) r6
        L3e:
            java.lang.Object r7 = r7.l2
            com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel r7 = (com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel) r7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            r7.getClass()
            java.util.List r1 = r8.getData()
            if (r1 == 0) goto Ld8
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L5d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r1.next()
            X.0LcH r0 = (X.C550860LcH) r0
            java.lang.String r0 = r0.LIZIZ()
            r2.add(r0)
            goto L5d
        L71:
            r6 = r3
            goto L3c
        L73:
            r6 = r3
            goto L3e
        L75:
            java.util.List r0 = r8.getData()
            if (r0 == 0) goto Ld5
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            if (r1 == 0) goto Ld5
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel r0 = (com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel) r0
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.kl1()
            r0.setValue(r1)
            goto Ld5
        L8d:
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r2)
            r4 = 1
            if (r5 == 0) goto Ld8
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Ld8
            boolean r3 = com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpExp.LIZ()
            com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi r2 = com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil.LIZ
            java.lang.String r1 = com.common.utils.UExKt.LIZLLL(r5)
            java.lang.String r0 = com.common.utils.UExKt.LIZLLL(r5)
            io.reactivex.Observable r1 = r2.getImWidgetFriendInfo(r1, r4, r0, r3)
            java.lang.String r0 = "getImWidgetFriendInfo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Observable r4 = X.C03WD.LIZ(r1)
            kotlin.jvm.internal.ALambdaS486S0200000_13 r1 = new kotlin.jvm.internal.ALambdaS486S0200000_13
            r0 = 81
            r1.<init>(r7, r6, r0)
            Y.AConsumerS100S0100000_13 r3 = new Y.AConsumerS100S0100000_13
            r0 = 55
            r3.<init>(r1, r0)
            r0 = 352(0x160, float:4.93E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r2 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r2 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r2
            Y.AConsumerS100S0100000_13 r1 = new Y.AConsumerS100S0100000_13
            r0 = 55
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
        Ld5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld8:
            java.lang.String r1 = "WidgetEditListViewModel"
            java.lang.String r0 = "fetchWidgetData but uidList is empty"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
            goto Ld5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS35S2100000_13.invoke$5(kotlin.jvm.internal.ALambdaS35S2100000_13, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S2100000_13(String str, String str2, StoryGroupPFPMessageTipsCellLogic storyGroupPFPMessageTipsCellLogic, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = storyGroupPFPMessageTipsCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S2100000_13(WidgetEditListViewModel widgetEditListViewModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = widgetEditListViewModel;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S2100000_13(String str, String str2, StoryGroupPFPVideoMessageTipsCellLogic storyGroupPFPVideoMessageTipsCellLogic, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = storyGroupPFPVideoMessageTipsCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S2100000_13(String str, MixStruct mixStruct, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = mixStruct;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S2100000_13(String str, SharedAlbumFeedPresenter sharedAlbumFeedPresenter, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = sharedAlbumFeedPresenter;
        this.s1 = str2;
    }
}
