package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C0XNL;
import X.C1035830cx8;
import X.C1036530cyG;
import X.C1037030cz4;
import X.C1044620dBJ;
import X.C1053000dOp;
import X.C10W6;
import X.C1317804yz;
import X.C1317904z0;
import X.C1366290lY8;
import X.C1366310lYA;
import X.InterfaceC1036180cxh;
import X.RunnableC1035880cxD;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHLivePhotoTagPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentFeedVHLivePhotoTagPresenter extends AbstractC1035510cwc {
    public DuxPopover i;

    @Override // X.AbstractC1035870cxC
    public final boolean Z() {
        return true;
    }

    @Override // X.AbstractC1035870cxC
    public final void c0() {
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedVHLivePhotoTagUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Aweme awemeT = T();
        if (awemeT == null) {
            return false;
        }
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.B) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (!C1044620dBJ.LJJIJLIJ(iIntValue, awemeT)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHLivePhotoTagPresenter(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035870cxC
    public final void d0(int i) {
        final View viewViewNullable = getQuery().find(R.id.d_a_res_0x7f0a2024).viewNullable();
        if (viewViewNullable != null) {
            viewViewNullable.getVisibility();
            TimonTransmit.android_view_View_postDelayed(viewViewNullable, new Runnable() { // from class: X.0cxc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (viewViewNullable.getVisibility() == 0) {
                        this.e0("show");
                    }
                }
            }, 500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    @Override // X.AbstractC1035870cxC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(int r5) {
        /*
            r4 = this;
            boolean r0 = com.ss.android.ugc.aweme.comment.experiment.CommentMultiIImagesOptSettings.LIZ()
            r3 = 0
            if (r0 == 0) goto L1e
            X.0cyG r0 = r4.V()
            if (r0 == 0) goto L1e
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.n
            if (r0 == 0) goto L1e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            return
        L1e:
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r4.getQuery()
            r0 = 2131370020(0x7f0a2024, float:1.8360035E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r2 = r0.viewNullable()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.T()
            if (r0 == 0) goto L48
            boolean r0 = X.C1044620dBJ.LJJIJLIJ(r5, r0)
            r1 = 1
            if (r0 != r1) goto L48
        L3a:
            X.0cxD r0 = new X.0cxD
            r0.<init>(r4, r3)
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
            if (r2 == 0) goto L47
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r2, r1)
        L47:
            return
        L48:
            r1 = 0
            r3 = 8
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHLivePhotoTagPresenter.X(int):void");
    }

    public final void e0(String str) {
        String str2;
        String aid;
        String authorUid;
        String cid;
        C1035830cx8 c1035830cx8 = this.d;
        String strLJIIIIZZ = null;
        if (c1035830cx8 != null) {
            str2 = c1035830cx8.LJFF;
        } else {
            str2 = null;
        }
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.f;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        Comment comment = this.g;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        Comment comment2 = this.g;
        if (comment2 != null) {
            strLJIIIIZZ = C1044620dBJ.LJIIIIZZ(comment2);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(authorUid) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_id", cid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_user_id", strLJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_inner_live_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCmtInnerLiveButton", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.AbstractC1035510cwc, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Aweme aweme;
        List<ImageUrlStruct> list;
        super.onBind(qModel);
        boolean zLJJIJIL = C1044620dBJ.LJJIJIL(this.g);
        View viewViewNullable = getQuery().find(R.id.d_a_res_0x7f0a2024).viewNullable();
        if (viewViewNullable != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewViewNullable);
            c1317904z0LIZ.LIZ(R.color.__res_0x7f060078);
            c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(4.0d));
            c1317904z0LIZ.LIZJ();
        }
        DuxImageView duxImageView = (DuxImageView) getQuery().find(R.id.d_c_res_0x7f0a2026).viewNullable();
        if (duxImageView != null) {
            CommentColorUtil commentColorUtil = CommentColorUtil.LIZ;
            CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
            commentColorUtil.getClass();
            CommentColorUtil.LJ(duxImageView, R.color.ConstTextInverse, commentColorMode);
        }
        DuxImageView duxImageView2 = (DuxImageView) getQuery().find(R.id.d_b_res_0x7f0a2025).viewNullable();
        if (duxImageView2 != null) {
            CommentColorUtil commentColorUtil2 = CommentColorUtil.LIZ;
            CommentColorMode commentColorMode2 = CommentColorMode.MODE_LIGHT;
            commentColorUtil2.getClass();
            CommentColorUtil.LJ(duxImageView2, R.color.ConstTextInverse, commentColorMode2);
        }
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHLivePhotoTagPresenter.onBind.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                    Boolean boolValueOf;
                    FragmentActivity activity = CommentFeedVHLivePhotoTagPresenter.this.a.getActivity();
                    String simpleName = null;
                    if (activity != null) {
                        final CommentFeedVHLivePhotoTagPresenter commentFeedVHLivePhotoTagPresenter = CommentFeedVHLivePhotoTagPresenter.this;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CommentFeed#ImageVH: LiveTag, onClick ");
                        DuxPopover duxPopover = commentFeedVHLivePhotoTagPresenter.i;
                        if (duxPopover != null) {
                            boolValueOf = Boolean.valueOf(duxPopover.isShowing());
                        } else {
                            boolValueOf = null;
                        }
                        sb.append(boolValueOf);
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        DuxPopover duxPopover2 = commentFeedVHLivePhotoTagPresenter.i;
                        if (duxPopover2 == null || !duxPopover2.isShowing()) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                            builder.setUseDefaultView(false);
                            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06012a));
                            builder.LJJIIJZLJL = true;
                            builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                            C1366310lYA c1366310lYA = new C1366310lYA(activity);
                            C1366310lYA.LIZ(c1366310lYA, C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109a5), new ALambdaS497S0200000_24(commentFeedVHLivePhotoTagPresenter, booleanRef, 67), false, 12);
                            C1366310lYA.LIZ(c1366310lYA, C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109a4), new ALambdaS497S0200000_24(commentFeedVHLivePhotoTagPresenter, booleanRef, 68), false, 12);
                            C1366290lY8 c1366290lY8LIZIZ = c1366310lYA.LIZIZ();
                            c1366290lY8LIZIZ.setElevation(100.0f);
                            builder.setView(c1366290lY8LIZIZ);
                            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0cyH
                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                public final void bubbleDismiss() {
                                    C1053000dOp.LJI("CommentFeed#ImageVH: LiveTag, dismiss");
                                    C1036530cyG c1036530cyGV = commentFeedVHLivePhotoTagPresenter.V();
                                    if (c1036530cyGV != null) {
                                        c1036530cyGV.z = false;
                                    }
                                    CommentFeedVHLivePhotoTagPresenter commentFeedVHLivePhotoTagPresenter2 = commentFeedVHLivePhotoTagPresenter;
                                    commentFeedVHLivePhotoTagPresenter2.i = null;
                                    if (!booleanRef.element) {
                                        commentFeedVHLivePhotoTagPresenter2.e0("close");
                                    }
                                    booleanRef.element = false;
                                }
                            });
                            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0cyK
                                @Override // X.InterfaceC1036180cxh
                                public final void bubbleShow() {
                                    C1053000dOp.LJI("CommentFeed#ImageVH: LiveTag, show");
                                    C1036530cyG c1036530cyGV = commentFeedVHLivePhotoTagPresenter.V();
                                    if (c1036530cyGV != null) {
                                        c1036530cyGV.z = true;
                                    }
                                }
                            };
                            builder.getClass();
                            builder.LJIJJLI = interfaceC1036180cxh;
                            builder.LIZ(80);
                            DuxPopover duxPopoverBuild = builder.build();
                            commentFeedVHLivePhotoTagPresenter.i = duxPopoverBuild;
                            if (duxPopoverBuild != null) {
                                PopoverHelper popoverHelper = PopoverHelper.LIZ;
                                Intrinsics.checkNotNull(view);
                                popoverHelper.showPopoverSmartly(duxPopoverBuild, view, 80, true, 0.0f, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
                                commentFeedVHLivePhotoTagPresenter.e0("open_menu");
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.uim.fra.vie.CommentFeedVHLivePhotoTagPresenter$onBind$4", "com_ss_android_ugc_aweme_commentfeed_uimodule_fragment_viewholder_CommentFeedVHLivePhotoTagPresenter$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        int i = 0;
        if (!C1037030cz4.LIZJ() || (aweme = this.h) == null || (list = aweme.images) == null || list.size() <= 1) {
            if (!zLJJIJIL) {
                i = 8;
            }
            ThreadUtils.runOnUiThread(new RunnableC1035880cxD(this, i));
            if (viewViewNullable != null) {
                ViewExtentionKt.LIZIZ(viewViewNullable, zLJJIJIL);
            }
        }
    }
}
