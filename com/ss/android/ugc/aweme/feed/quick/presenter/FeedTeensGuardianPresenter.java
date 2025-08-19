package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C0XNL;
import X.C1225390hss;
import X.C1972707hK;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedTeensGuardianModule;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class FeedTeensGuardianPresenter extends FeedKtAsyncPresenter implements View.OnClickListener {
    public final Lazy q = LazyKt__LazyJVMKt.lazy((FeedTeensGuardianPresenter$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedTeensGuardianPresenter$mHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedTeensGuardianPresenter$mHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new Function0<Runnable>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedTeensGuardianPresenter$mTeensGuardianHideRunnable$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Runnable invoke() {
            final FeedTeensGuardianPresenter feedTeensGuardianPresenter = this.this$0;
            return new Runnable() { // from class: X.0Vrm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context;
                    View view = feedTeensGuardianPresenter.getView();
                    View view2 = feedTeensGuardianPresenter.getView();
                    if (view2 != null) {
                        context = view2.getContext();
                    } else {
                        context = null;
                    }
                    C815150Vra.LIZLLL(view, (int) UIUtils.dip2Px(context, -83.0f), 0, false);
                }
            };
        }
    });
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new Function0<Runnable>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedTeensGuardianPresenter$mTeensGuardianShowRunnable$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Runnable invoke() {
            final FeedTeensGuardianPresenter feedTeensGuardianPresenter = this.this$0;
            return new Runnable() { // from class: X.0Vrn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C815150Vra.LIZLLL(feedTeensGuardianPresenter.getView(), 0, 360, true);
                }
            };
        }
    });

    static {
        new Object() { // from class: X.0VwU
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.q.getValue(), null);
    }

    public final TextView LJJJJLI() {
        return (TextView) getQuery().LJIIJ(R.id._90_res_0x7f0a05f3).LJJIJIL();
    }

    public final TextView LJJJLIIL() {
        return (TextView) getQuery().LJIIJ(R.id.f7i).LJJIJIL();
    }

    public final void LJJJJLL() {
        List<InteractStickerStruct> interactStickerStructs;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (interactStickerStructs = awemeLJJIJLIJ.getInteractStickerStructs()) != null) {
            Iterator<InteractStickerStruct> it = interactStickerStructs.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next().getType() == 7) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf != null) {
                numValueOf.intValue();
                List<InteractStickerStruct> interactStickerStructs2 = awemeLJJIJLIJ.getInteractStickerStructs();
                if (interactStickerStructs2 != null) {
                    interactStickerStructs2.remove(numValueOf.intValue());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String desc;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageSelected: ");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            desc = awemeLJJIJLIJ.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.q.getValue(), null);
        ((Handler) this.q.getValue()).post((Runnable) this.r.getValue());
        ((Handler) this.q.getValue()).postDelayed((Runnable) this.s.getValue(), 100L);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
            eventMapBuilderNewBuilder.appendParam("author_id", awemeLJJIJLIJ2.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("group_id", awemeLJJIJLIJ2.getAid());
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(awemeLJJIJLIJ2.getAid()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("parent_vote_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teens.TeensUtils", "com.ss.android.ugc.aweme.teens.TeensUtils", "mobShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJZ(this, view);
        } else {
            OperateMonitor.onClick(view, FeedTeensGuardianPresenter.class.getName());
            LJJJJZ(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String question;
        String string;
        String string2;
        VoteStruct voteStruct;
        List<OptionsBean> options;
        VoteStruct voteStruct2;
        List<OptionsBean> options2;
        VoteStruct voteStruct3;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id._3du_res_0x7f0abef2);
            InteractStickerStruct interactStickerStructLJ = C1225390hss.LJ(awemeLJJIJLIJ);
            if (interactStickerStructLJ == null || (voteStruct3 = interactStickerStructLJ.getVoteStruct()) == null || (question = voteStruct3.getQuestion()) == null) {
                question = "你愿意给自己的孩子看这条内容吗";
            }
            asyncQueryLJIIJ.LJJIII(question);
            AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.f7i);
            InteractStickerStruct interactStickerStructLJ2 = C1225390hss.LJ(awemeLJJIJLIJ);
            if (interactStickerStructLJ2 != null && (voteStruct2 = interactStickerStructLJ2.getVoteStruct()) != null && (options2 = voteStruct2.getOptions()) != null) {
                Iterator<T> it = options2.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(((OptionsBean) it.next()).getOptionText());
                    if (JSONObjectProtectorUtils.getInt(jSONObject, "index") == 1002) {
                        string = JSONObjectProtectorUtils.getString(jSONObject, "text");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        break;
                    }
                }
                string = "不愿意";
            } else {
                string = "不愿意";
            }
            asyncQueryLJIIJ2.LJJIII(string);
            asyncQueryLJIIJ2.LJFF(this);
            AsyncQuery asyncQueryLJIIJ3 = getQuery().LJIIJ(R.id._90_res_0x7f0a05f3);
            InteractStickerStruct interactStickerStructLJ3 = C1225390hss.LJ(awemeLJJIJLIJ);
            if (interactStickerStructLJ3 != null && (voteStruct = interactStickerStructLJ3.getVoteStruct()) != null && (options = voteStruct.getOptions()) != null) {
                Iterator<T> it2 = options.iterator();
                while (it2.hasNext()) {
                    JSONObject jSONObject2 = new JSONObject(((OptionsBean) it2.next()).getOptionText());
                    if (JSONObjectProtectorUtils.getInt(jSONObject2, "index") == 1001) {
                        string2 = JSONObjectProtectorUtils.getString(jSONObject2, "text");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        break;
                    }
                }
                string2 = "愿意";
            } else {
                string2 = "愿意";
            }
            asyncQueryLJIIJ3.LJJIII(string2);
            asyncQueryLJIIJ3.LJFF(this);
            getQuery().LJIIJ(R.id.ld__res_0x7f0a4d7b).LJFF(this);
            getQuery().LJJ(new ALambdaS850S0100000_19(this, 465));
        }
    }

    public static void LJJJJZ(FeedTeensGuardianPresenter feedTeensGuardianPresenter, View view) {
        Integer numValueOf;
        VoteStruct voteStruct;
        VoteStruct voteStruct2;
        List<OptionsBean> options;
        VoteStruct voteStruct3;
        VoteStruct voteStruct4;
        List<OptionsBean> options2;
        String simpleName = null;
        if (feedTeensGuardianPresenter.LJJIJLIJ() != null) {
            if (view != null) {
                numValueOf = Integer.valueOf(view.getId());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() == R.id.ld__res_0x7f0a4d7b) {
                feedTeensGuardianPresenter.getQContext().getUiManager().setVisibility(FeedTeensGuardianModule.class, 8);
                feedTeensGuardianPresenter.LJJJJLL();
            } else {
                long voteId = 0;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == R.id._90_res_0x7f0a05f3) {
                        TextView textViewLJJJJLI = feedTeensGuardianPresenter.LJJJJLI();
                        if (textViewLJJJJLI != null) {
                            textViewLJJJJLI.setBackgroundResource(R.drawable.__res_0x7f0815c7);
                        }
                        TextView textViewLJJJLIIL = feedTeensGuardianPresenter.LJJJLIIL();
                        if (textViewLJJJLIIL != null) {
                            textViewLJJJLIIL.setBackgroundResource(R.drawable.__res_0x7f0815c5);
                        }
                        TextView textViewLJJJJLI2 = feedTeensGuardianPresenter.LJJJJLI();
                        if (textViewLJJJJLI2 != null) {
                            textViewLJJJJLI2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textViewLJJJJLI2.getContext().getResources(), R.color.__res_0x7f06007d));
                            textViewLJJJJLI2.getText().toString();
                        }
                        TextView textViewLJJJLIIL2 = feedTeensGuardianPresenter.LJJJLIIL();
                        if (textViewLJJJLIIL2 != null) {
                            textViewLJJJLIIL2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textViewLJJJLIIL2.getContext().getResources(), R.color.__res_0x7f061742));
                        }
                        Aweme aweme = feedTeensGuardianPresenter.LJJIJLIJ();
                        Intrinsics.checkNotNull(aweme);
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        InteractStickerStruct interactStickerStructLJ = C1225390hss.LJ(aweme);
                        if (interactStickerStructLJ != null && (voteStruct4 = interactStickerStructLJ.getVoteStruct()) != null && (options2 = voteStruct4.getOptions()) != null) {
                            Iterator<T> it = options2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                OptionsBean optionsBean = (OptionsBean) it.next();
                                if (JSONObjectProtectorUtils.getInt(new JSONObject(optionsBean.getOptionText()), "index") == 1001) {
                                    optionsBean.getOptionId();
                                    break;
                                }
                            }
                        }
                        Aweme aweme2 = feedTeensGuardianPresenter.LJJIJLIJ();
                        Intrinsics.checkNotNull(aweme2);
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        InteractStickerStruct interactStickerStructLJ2 = C1225390hss.LJ(aweme2);
                        if (interactStickerStructLJ2 != null && (voteStruct3 = interactStickerStructLJ2.getVoteStruct()) != null) {
                            voteId = voteStruct3.getVoteId();
                        }
                        final Long lValueOf = Long.valueOf(voteId);
                        EventBusWrapper.post(new Object(lValueOf) { // from class: X.0VwV
                            public final Object LIZ;

                            {
                                this.LIZ = lValueOf;
                            }
                        });
                        feedTeensGuardianPresenter.getQContext().getUiManager().setVisibility(FeedTeensGuardianModule.class, 8);
                        feedTeensGuardianPresenter.LJJJJLL();
                        Aweme awemeLJJIJLIJ = feedTeensGuardianPresenter.LJJIJLIJ();
                        Intrinsics.checkNotNull(awemeLJJIJLIJ);
                        C1225390hss.LJII(awemeLJJIJLIJ, "pass");
                    } else if (numValueOf.intValue() == R.id.f7i) {
                        TextView textViewLJJJLIIL3 = feedTeensGuardianPresenter.LJJJLIIL();
                        if (textViewLJJJLIIL3 != null) {
                            textViewLJJJLIIL3.setBackgroundResource(R.drawable.__res_0x7f0815c7);
                        }
                        TextView textViewLJJJJLI3 = feedTeensGuardianPresenter.LJJJJLI();
                        if (textViewLJJJJLI3 != null) {
                            textViewLJJJJLI3.setBackgroundResource(R.drawable.__res_0x7f0815c5);
                        }
                        TextView textViewLJJJLIIL4 = feedTeensGuardianPresenter.LJJJLIIL();
                        if (textViewLJJJLIIL4 != null) {
                            textViewLJJJLIIL4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textViewLJJJLIIL4.getContext().getResources(), R.color.__res_0x7f06007d));
                            textViewLJJJLIIL4.getText().toString();
                        }
                        TextView textViewLJJJJLI4 = feedTeensGuardianPresenter.LJJJJLI();
                        if (textViewLJJJJLI4 != null) {
                            textViewLJJJJLI4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textViewLJJJJLI4.getContext().getResources(), R.color.__res_0x7f061742));
                        }
                        Aweme aweme3 = feedTeensGuardianPresenter.LJJIJLIJ();
                        Intrinsics.checkNotNull(aweme3);
                        Intrinsics.checkNotNullParameter(aweme3, "aweme");
                        InteractStickerStruct interactStickerStructLJ3 = C1225390hss.LJ(aweme3);
                        if (interactStickerStructLJ3 != null && (voteStruct2 = interactStickerStructLJ3.getVoteStruct()) != null && (options = voteStruct2.getOptions()) != null) {
                            Iterator<T> it2 = options.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                OptionsBean optionsBean2 = (OptionsBean) it2.next();
                                if (JSONObjectProtectorUtils.getInt(new JSONObject(optionsBean2.getOptionText()), "index") == 1002) {
                                    optionsBean2.getOptionId();
                                    break;
                                }
                            }
                        }
                        Aweme aweme4 = feedTeensGuardianPresenter.LJJIJLIJ();
                        Intrinsics.checkNotNull(aweme4);
                        Intrinsics.checkNotNullParameter(aweme4, "aweme");
                        InteractStickerStruct interactStickerStructLJ4 = C1225390hss.LJ(aweme4);
                        if (interactStickerStructLJ4 != null && (voteStruct = interactStickerStructLJ4.getVoteStruct()) != null) {
                            voteId = voteStruct.getVoteId();
                        }
                        final Long lValueOf2 = Long.valueOf(voteId);
                        EventBusWrapper.post(new Object(lValueOf2) { // from class: X.0VwV
                            public final Object LIZ;

                            {
                                this.LIZ = lValueOf2;
                            }
                        });
                        feedTeensGuardianPresenter.getQContext().getUiManager().setVisibility(FeedTeensGuardianModule.class, 8);
                        feedTeensGuardianPresenter.LJJJJLL();
                        Aweme awemeLJJIJLIJ2 = feedTeensGuardianPresenter.LJJIJLIJ();
                        Intrinsics.checkNotNull(awemeLJJIJLIJ2);
                        C1225390hss.LJII(awemeLJJIJLIJ2, "fail");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(feedTeensGuardianPresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedTeensGuardianPresenter", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedTeensGuardianPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
