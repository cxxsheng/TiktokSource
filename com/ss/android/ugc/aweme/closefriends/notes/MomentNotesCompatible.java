package com.ss.android.ugc.aweme.closefriends.notes;

import X.AbstractC1407010mbo;
import X.C0UTU;
import X.C1406280mad;
import X.C1406900mbd;
import X.C1406970mbk;
import X.C1407000mbn;
import X.C1407020mbp;
import X.C1407050mbs;
import X.C1789000wXv;
import X.C1844710xzm;
import X.C194921117s;
import X.C21629419e5;
import X.C2319041FjH;
import X.C802830VUo;
import X.C809602zD;
import X.C8284035j;
import X.InterfaceC2359351HHe;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentAudioConsumeExperiment;
import com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentReachTrackMonitor;
import com.ss.android.ugc.aweme.closefriends.notes.MomentNotesCompatible;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.closefriends.notes.UpdateOpType;
import com.ss.android.ugc.aweme.closefriends.notes.presenter.MomentBubbleShowReplyPresenter;
import com.ss.android.ugc.aweme.closefriends.notes.view.MomentNotesBubbleView;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.OperateType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.usercenter.model.NotesType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS53S0210000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentNotesCompatible implements InterfaceC2359351HHe {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public final Function1<Boolean, Unit> LIZIZ;
    public boolean LIZJ;
    public C1406900mbd LIZLLL;
    public MomentBubbleShowReplyPresenter LJ;
    public MomentNotesBubbleView LJFF;
    public final C1406970mbk LJI;

    public final String LIZJ() {
        String str;
        C1406900mbd c1406900mbd = this.LIZLLL;
        if (c1406900mbd == null || (str = c1406900mbd.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2359351HHe
    public final boolean isValid() {
        if (C8284035j.LIZ() && C194921117s.LIZIZ.LJIIJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2359351HHe
    public final void unBind() {
        LIZIZ();
        this.LIZLLL = null;
        this.LJ = null;
        EventBusWrapper.unregister(this);
        C1406970mbk c1406970mbk = this.LJI;
        c1406970mbk.getClass();
        c1406970mbk.LIZ = "";
        ALog.i("MomentNotesCompatible", "onDestroy");
    }

    public final void LIZIZ() {
        String str;
        Function1<Boolean, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        MomentNotesBubbleView momentNotesBubbleView = this.LJFF;
        if (momentNotesBubbleView != null) {
            momentNotesBubbleView.setVisibility(8);
        }
        this.LIZJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss bubble: ");
        C1406900mbd c1406900mbd = this.LIZLLL;
        if (c1406900mbd == null || (str = c1406900mbd.LIZ) == null) {
            str = "self";
        }
        sb.append(str);
        ALog.i("MomentNotesCompatible", StringBuilderCache.release(sb));
    }

    public final void LJIIIZ() {
        String str;
        NotesInfo notesInfoLJIIIIZZ;
        NotesInfo notesInfoLJIIIIZZ2;
        C1406900mbd c1406900mbd = this.LIZLLL;
        String str2 = null;
        if (c1406900mbd != null) {
            str2 = c1406900mbd.LIZ;
        }
        if (Intrinsics.areEqual(str2, AccountProxyService.userService().getCurUserId())) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            C1407050mbs c1407050mbs = C1407050mbs.LIZIZ;
            Intrinsics.checkNotNull(curUserId);
            C1407000mbn c1407000mbnNc = c1407050mbs.Nc(curUserId);
            if (c1407000mbnNc.LIZIZ) {
                LIZIZ();
            } else {
                NotesInfo notesInfo = c1407000mbnNc.LIZ;
                if (notesInfo != null && (notesInfoLJIIIIZZ2 = LJIIIIZZ(notesInfo)) != null) {
                    LJI(true, curUserId, notesInfoLJIIIIZZ2);
                } else if (C8284035j.LIZ()) {
                    LJII(c1407000mbnNc.LIZ);
                } else {
                    LIZIZ();
                }
            }
        } else {
            C1406900mbd c1406900mbd2 = this.LIZLLL;
            if (c1406900mbd2 != null && c1406900mbd2.LIZ != null) {
                if (c1406900mbd2 != null && (str = c1406900mbd2.LIZ) != null) {
                    NotesInfo notesInfo2 = C1407050mbs.LIZIZ.Nc(str).LIZ;
                    if (notesInfo2 != null && (notesInfoLJIIIIZZ = LJIIIIZZ(notesInfo2)) != null) {
                        LJI(false, str, notesInfoLJIIIIZZ);
                    } else {
                        LIZIZ();
                    }
                }
            } else {
                LIZIZ();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update(): showing = ");
        sb.append(this.LIZJ);
        ALog.d("MomentNotesCompatible", StringBuilderCache.release(sb));
    }

    public final void LJ(boolean z) {
        C1406900mbd c1406900mbd = this.LIZLLL;
        View view = null;
        if (c1406900mbd != null) {
            view = c1406900mbd.LIZLLL;
            View view2 = c1406900mbd.LJ;
            if (view2 != null && view2.getVisibility() == 0) {
                view = view2;
            }
        }
        IIMInternalService.Companion.getClass();
        IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(C2319041FjH.LIZIZ, C1844710xzm.LIZ().getUtilService().LIZJ(this.LIZ), new MomentPageEnterParamsBuilder(new ALambdaS53S0210000_29(view, this, z, 0)), null, null, 12, null);
    }

    public final void LJFF(boolean z) {
        if (z && C8284035j.LIZ()) {
            LJII(null);
        } else {
            LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sonDelete isSelf: ");
        sb.append(z);
        ALog.i("MomentNotesCompatible", StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (13 != event.LIZ) {
            return;
        }
        Object obj = event.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById((String) obj);
        if (awemeById != null && awemeById.cfItemType == 7) {
            boolean zIsLike = awemeById.isLike();
            Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
            String authorUid = awemeById.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            String aid = awemeById.getAid();
            if (aid == null) {
                aid = "";
            }
            NotesDataCenter.LJ(authorUid, aid, zIsLike);
        }
    }

    public static NotesInfo LJIIIIZZ(NotesInfo notesInfo) {
        long jLongValue;
        long jLIZ = C802830VUo.LIZ();
        Long createTime = notesInfo.getCreateTime();
        if (createTime != null) {
            jLongValue = createTime.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLIZ >= jLongValue + 86400) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NotesInfo has been filtered as takeBubbleTtl info = ");
            sb.append(new Pair(notesInfo.getItemId(), notesInfo.getText()));
            log.d("MomentNotesCompatible", StringBuilderCache.release(sb));
            return null;
        }
        return notesInfo;
    }

    @Override // X.InterfaceC2359351HHe
    public final void LIZ(C1406900mbd c1406900mbd) {
        FragmentActivity fragmentActivity;
        if (c1406900mbd != null) {
            C1406900mbd c1406900mbd2 = this.LIZLLL;
            if (c1406900mbd2 != null && Intrinsics.areEqual(c1406900mbd.LIZ, c1406900mbd2.LIZ)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind ");
            sb.append(c1406900mbd.LIZ);
            ALog.d("MomentNotesCompatible", StringBuilderCache.release(sb));
            this.LIZLLL = c1406900mbd;
            EventBusWrapper.register(this);
            Activity activityLIZ = ContextExtKt.LIZ(this.LIZ);
            MomentBubbleShowReplyPresenter momentBubbleShowReplyPresenter = null;
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                momentBubbleShowReplyPresenter = new MomentBubbleShowReplyPresenter(fragmentActivity);
            }
            this.LJ = momentBubbleShowReplyPresenter;
            C1406970mbk c1406970mbk = this.LJI;
            String uid = LIZJ();
            c1406970mbk.getClass();
            Intrinsics.checkNotNullParameter(uid, "uid");
            c1406970mbk.LIZ = uid;
            LJIIIZ();
        }
    }

    public final void LJII(final NotesInfo notesInfo) {
        String itemId;
        Function1<Boolean, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        final String curUserId = AccountProxyService.userService().getCurUserId();
        final MomentNotesBubbleView momentNotesBubbleView = this.LJFF;
        if (momentNotesBubbleView == null) {
            return;
        }
        momentNotesBubbleView.LIZLLL(null, null, true);
        momentNotesBubbleView.setVisibility(0);
        C1407050mbs c1407050mbs = C1407050mbs.LIZIZ;
        Intrinsics.checkNotNull(curUserId);
        if (notesInfo != null) {
            itemId = notesInfo.getItemId();
        } else {
            itemId = null;
        }
        if (c1407050mbs.Ic(curUserId, itemId)) {
            C1406280mad.LIZ("notes_cell_show", curUserId, null);
            Map<String, C1789000wXv> map = MomentReachTrackMonitor.LIZ;
            MomentReachTrackMonitor.LIZ(curUserId, "bubble");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(momentNotesBubbleView, new View.OnClickListener() { // from class: X.0QS4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0QS4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0QS4 c0qs4, View view) {
                String simpleName;
                if (!NoDoubleClickUtils.isDoubleClick(momentNotesBubbleView)) {
                    this.LJ(false);
                    Intrinsics.checkNotNull(curUserId);
                    C1406280mad.LIZ("notes_cell_click", curUserId, notesInfo);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0qs4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.not8.MomentNotesCompatible$showPublish$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_closefriends_notes_MomentNotesCompatible$showPublish$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.LIZJ = true;
        ALog.i("MomentNotesCompatible", "show publish bubble");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1407020mbp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event action is ");
        sb.append(event.LIZ);
        sb.append(", event uid: ");
        sb.append(event.LIZIZ);
        sb.append(" in MomentColorRingController");
        ALog.i("MomentNotesCompatible", StringBuilderCache.release(sb));
        int i = event.LIZ;
        if (i == 1) {
            LJIIIZ();
        } else if (i == 0) {
            LIZIZ();
        } else {
            if (i != 6) {
                return;
            }
            LJIIIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0mbk] */
    public MomentNotesCompatible(Context context, Function1<? super Boolean, Unit> function1) {
        LifecycleOwner lifecycleOwner;
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = function1;
        final String strLIZJ = LIZJ();
        ?? r1 = new AbstractC1407010mbo(strLIZJ) { // from class: X.0mbk
            @Override // X.AbstractC1407010mbo
            public final void LIZ(C1406990mbm struct) {
                String text;
                Activity activityLIZ;
                Intrinsics.checkNotNullParameter(struct, "struct");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNotesChange listenerUid = ");
                sb.append(this.LIZ);
                sb.append(", holderUid = ");
                sb.append(this.LIZIZ.LIZJ());
                sb.append(", notesContent = ");
                NotesInfo notesInfo = struct.LIZIZ;
                if (notesInfo != null) {
                    text = notesInfo.getText();
                } else {
                    text = null;
                }
                sb.append(text);
                ALog.i("MomentNotesCompatible", StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(this.LIZIZ.LIZJ(), this.LIZ)) {
                    return;
                }
                boolean zAreEqual = Intrinsics.areEqual(this.LIZIZ.LIZJ(), AccountProxyService.userService().getCurUserId());
                UpdateOpType updateOpType = struct.LIZLLL;
                if (updateOpType == UpdateOpType.DELETE) {
                    this.LIZIZ.LJFF(zAreEqual);
                    return;
                }
                if (updateOpType == UpdateOpType.PUBLISH_FAIL) {
                    NotesInfo notesInfo2 = struct.LIZIZ;
                    MomentNotesCompatible momentNotesCompatible = this.LIZIZ;
                    if (notesInfo2 != null) {
                        momentNotesCompatible.LJI(true, momentNotesCompatible.LIZJ(), notesInfo2);
                    } else {
                        momentNotesCompatible.LJFF(true);
                    }
                    MomentNotesCompatible momentNotesCompatible2 = this.LIZIZ;
                    C1406900mbd c1406900mbd = momentNotesCompatible2.LIZLLL;
                    if (c1406900mbd == null || !c1406900mbd.LJIIIIZZ || (activityLIZ = ContextExtKt.LIZ(momentNotesCompatible2.LIZ)) == null) {
                        return;
                    }
                    C1407050mbs.LIZIZ.Sc(activityLIZ, struct.LIZJ);
                    return;
                }
                NotesInfo notesInfo3 = struct.LIZIZ;
                if (notesInfo3 != null) {
                    this.LIZIZ.getClass();
                    NotesInfo notesInfoLJIIIIZZ = MomentNotesCompatible.LJIIIIZZ(notesInfo3);
                    if (notesInfoLJIIIIZZ != null) {
                        MomentNotesCompatible momentNotesCompatible3 = this.LIZIZ;
                        if (struct.LIZLLL == UpdateOpType.PUBLISH_SUCCESS) {
                            NotesInfo notesInfo4 = struct.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("tryUpdateNotesInfo call isDialogShowing = ");
                            sb2.append(C1406910mbe.LIZJ);
                            sb2.append(", notes = ");
                            sb2.append(notesInfo4);
                            ALog.i("NotesQuickActionPanel", StringBuilderCache.release(sb2));
                            if (C1406910mbe.LIZJ) {
                                C1406910mbe.LIZIZ = notesInfo4;
                                C1406910mbe.LIZIZ();
                            }
                        }
                        momentNotesCompatible3.LJI(zAreEqual, momentNotesCompatible3.LIZJ(), notesInfoLJIIIIZZ);
                        return;
                    }
                }
                this.LIZIZ.LJIIIZ();
            }
        };
        this.LJI = r1;
        C1407050mbs.LIZIZ.Bc(r1);
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0mbl
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unregisterNotesChangeListener uid = ");
                    sb.append(this.a.LIZJ());
                    ALog.i("MomentNotesCompatible", StringBuilderCache.release(sb));
                    C1407050mbs.LIZIZ.Oc(this.a.LJI);
                    EventBusWrapper.unregister(this.a);
                    lifecycle.removeObserver(this);
                    this.a.LJFF = null;
                }
            });
        }
    }

    public final void LIZLLL(final String str, final boolean z) {
        View view;
        final boolean z2;
        C1406900mbd c1406900mbd = this.LIZLLL;
        final View view2 = null;
        if (c1406900mbd != null) {
            view = c1406900mbd.LIZLLL;
            view2 = c1406900mbd.LJ;
        } else {
            view = null;
        }
        if (C8284035j.LIZ() && CloseFriendsRelationService.LIZIZ.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (view2 == null || view2.getVisibility() != 0) {
            view2 = view;
        }
        C2319041FjH c2319041FjH = C2319041FjH.LIZIZ;
        Context context = this.LIZ;
        MomentPageEnterParamsBuilder momentPageEnterParamsBuilder = new MomentPageEnterParamsBuilder(new Function1<MomentPageEnterParamsBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.notes.MomentNotesCompatible$jumpToNotes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MomentPageEnterParamsBuilder momentPageEnterParamsBuilder2) {
                String str2;
                String curUserId;
                View view3;
                MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = momentPageEnterParamsBuilder2;
                Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
                MomentPageEnterParamsBuilder.setInsertedAwemeId(str);
                if (z) {
                    str2 = "my_notes_cell";
                } else {
                    str2 = "others_notes_cell";
                }
                MomentPageEnterParamsBuilder.setEnterFrom(str2);
                View view4 = null;
                if (z2) {
                    curUserId = AccountProxyService.userService().getCurUserId();
                } else {
                    curUserId = null;
                }
                MomentPageEnterParamsBuilder.setUserId(curUserId);
                MomentPageEnterParamsBuilder.setViewToAnim(view2);
                C1406900mbd c1406900mbd2 = this.LIZLLL;
                if (c1406900mbd2 != null) {
                    view3 = c1406900mbd2.LJFF;
                } else {
                    view3 = null;
                }
                MomentPageEnterParamsBuilder.setViewToAnimAvatar(view3);
                C1406900mbd c1406900mbd3 = this.LIZLLL;
                if (c1406900mbd3 != null) {
                    view4 = c1406900mbd3.LJI;
                }
                MomentPageEnterParamsBuilder.setViewToAnimContent(view4);
                MomentPageEnterParamsBuilder.setShowShareAnimEnter(true);
                MomentPageEnterParamsBuilder.setShowShareAnimExit(true);
                MomentPageEnterParamsBuilder.setRelationTag(0);
                MomentPageEnterParamsBuilder.setEnterType("feed");
                MomentPageEnterParamsBuilder.setPreviousPage("message");
                return Unit.INSTANCE;
            }
        });
        Bundle bundle = new Bundle();
        bundle.putString("anim_config", "anim_ring_transition");
        IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(c2319041FjH, context, momentPageEnterParamsBuilder, null, bundle, 4, null);
    }

    public final void LJI(final boolean z, final String str, final NotesInfo notesInfo) {
        String text;
        List<String> texts;
        String str2;
        Aweme aweme;
        Integer numValueOf;
        Function1<Boolean, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        final MomentNotesBubbleView momentNotesBubbleView = this.LJFF;
        if (momentNotesBubbleView == null) {
            return;
        }
        Integer notesType = notesInfo.getNotesType();
        int value = NotesType.TYPE_AUDIO.getValue();
        String aid = null;
        if (notesType != null && notesType.intValue() == value) {
            Double duration = notesInfo.getDuration();
            if (duration != null) {
                numValueOf = Integer.valueOf((int) duration.doubleValue());
            } else {
                numValueOf = null;
            }
            if (((Boolean) MomentAudioConsumeExperiment.LIZ.getValue()).booleanValue() && numValueOf != null && numValueOf.intValue() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(numValueOf);
                sb.append("''");
                text = StringBuilderCache.release(sb);
            } else {
                return;
            }
        } else {
            Integer notesType2 = notesInfo.getNotesType();
            int value2 = NotesType.TYPE_STORY_TEXT.getValue();
            if (notesType2 != null && notesType2.intValue() == value2 && (texts = notesInfo.getTexts()) != null && !texts.isEmpty() && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIIIIZZ()) {
                List<String> texts2 = notesInfo.getTexts();
                if (texts2 != null) {
                    text = CollectionsKt___CollectionsKt.joinToString$default(texts2, "\n", null, null, 0, null, null, 62, null);
                } else {
                    return;
                }
            } else {
                text = notesInfo.getText();
            }
        }
        if (text != null && text.length() != 0) {
            Integer notesType3 = notesInfo.getNotesType();
            text.toString();
            momentNotesBubbleView.LIZLLL(notesType3, text, false);
            momentNotesBubbleView.setVisibility(0);
            this.LIZJ = true;
            if (C1407050mbs.LIZIZ.Ic(str, notesInfo.getItemId())) {
                C1406280mad.LIZ("notes_cell_show", str, notesInfo);
            }
            Map<String, C1789000wXv> map = MomentReachTrackMonitor.LIZ;
            MomentReachTrackMonitor.LIZ(str, "bubble");
            MomentBubbleShowReplyPresenter momentBubbleShowReplyPresenter = this.LJ;
            if (momentBubbleShowReplyPresenter != null) {
                C1406900mbd c1406900mbd = this.LIZLLL;
                if (c1406900mbd != null) {
                    str2 = c1406900mbd.LIZ;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, AccountProxyService.userService().getCurUserId())) {
                    C0UTU c0utu = momentBubbleShowReplyPresenter.LJI;
                    if (c0utu != null && (aweme = c0utu.LIZ) != null) {
                        aid = aweme.getAid();
                    }
                    if (!Intrinsics.areEqual(aid, notesInfo.getItemId())) {
                        Aweme awemeLIZ = C809602zD.LIZ(notesInfo.getItemId());
                        if (awemeLIZ != null) {
                            momentBubbleShowReplyPresenter.LJI = new C0UTU(awemeLIZ, OperateType.PRELOAD, 4);
                        } else {
                            momentBubbleShowReplyPresenter.LIZIZ(notesInfo.getItemId(), true);
                        }
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(momentNotesBubbleView, new View.OnClickListener() { // from class: X.0mbh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1406940mbh.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:66:0x01e9  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(X.ViewOnClickListenerC1406940mbh r39, android.view.View r40) {
                    /*
                        Method dump skipped, instructions count: 912
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1406940mbh.LIZ(X.0mbh, android.view.View):void");
                }
            });
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show content bubble notes: ");
            sb2.append(notesInfo);
            ALog.i("MomentNotesCompatible", StringBuilderCache.release(sb2));
        }
    }
}
