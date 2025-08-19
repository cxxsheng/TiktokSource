package com.ss.android.ugc.aweme.search.widget;

import X.C08PU;
import X.C0G0D;
import X.C1220570hl6;
import X.C2205308dk;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrRefineExperiment;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackCategoryTag;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.widget.SearchLikeFeedbackDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes20.dex */
public final class SearchLikeFeedbackDialog extends BottomSheetDialogFragment {
    public static final C1220570hl6 Companion = new Object() { // from class: X.0hl6
    };
    public C2205308dk adapter;
    public Aweme aweme;
    public String channel;
    public DuxButton commitBtn;
    public View negativeFeedbackBtn;
    public View negativeFeedbackIcon;
    public View positiveFeedbackBtn;
    public View positiveFeedbackIcon;
    public View rootView;
    public String tag;
    public List<AdFeedbackTag> positiveReasons = new ArrayList();
    public List<AdFeedbackTag> negativeReasons = new ArrayList();

    public final void clickNegativeFeedbackBtn() {
        this.channel = "ad_dislike";
        freshPanel();
    }

    public final void clickPositiveFeedBackBtn() {
        this.channel = "ad_like";
        freshPanel();
    }

    public final void onItemSelectedChange() {
        Set<Integer> set;
        int size;
        C2205308dk c2205308dk = this.adapter;
        if (c2205308dk != null && (set = c2205308dk.c) != null && (size = set.size()) != 0) {
            DuxButton duxButton = this.commitBtn;
            if (duxButton != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("提交（");
                sb.append(size);
                sb.append((char) 65289);
                duxButton.setText(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        DuxButton duxButton2 = this.commitBtn;
        if (duxButton2 == null) {
            return;
        }
        duxButton2.setText("提交");
    }

    private final void bindView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view = this.rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.khx)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3731));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.negativeFeedbackBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.rootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kh0)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3732));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.positiveFeedbackBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.rootView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.khy);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.negativeFeedbackIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = this.rootView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.kh1);
        }
        this.positiveFeedbackIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        freshPanel();
    }

    private final void freshPanel() {
        if (Intrinsics.areEqual(this.channel, "ad_like")) {
            C2205308dk c2205308dk = this.adapter;
            if (c2205308dk != null) {
                List<AdFeedbackTag> list = this.positiveReasons;
                Intrinsics.checkNotNullParameter(list, "list");
                c2205308dk.b = list;
                c2205308dk.c.clear();
                c2205308dk.notifyDataSetChanged();
            }
            View view = this.negativeFeedbackIcon;
            if (view != null) {
                view.setSelected(false);
            }
            View view2 = this.positiveFeedbackIcon;
            if (view2 != null) {
                view2.setSelected(true);
            }
        } else {
            C2205308dk c2205308dk2 = this.adapter;
            if (c2205308dk2 != null) {
                List<AdFeedbackTag> list2 = this.negativeReasons;
                Intrinsics.checkNotNullParameter(list2, "list");
                c2205308dk2.b = list2;
                c2205308dk2.c.clear();
                c2205308dk2.notifyDataSetChanged();
            }
            View view3 = this.negativeFeedbackIcon;
            if (view3 != null) {
                view3.setSelected(true);
            }
            View view4 = this.positiveFeedbackIcon;
            if (view4 != null) {
                view4.setSelected(false);
            }
        }
        onItemSelectedChange();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.08g6] */
    private final void initPanel() {
        DuxButton duxButton;
        final RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.adapter = new C2205308dk(new C08PU() { // from class: X.08g6
            @Override // X.C08PU
            public final void LIZ() {
                this.LIZ.onItemSelectedChange();
            }
        });
        View view = this.rootView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p3a)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view2 = this.rootView;
        if (view2 != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.khw)) != null) {
            recyclerView.setAdapter(this.adapter);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 2, 1, false);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0BLf
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    Integer numValueOf;
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null && (numValueOf = Integer.valueOf(adapter.getItemViewType(i))) != null) {
                        if (numValueOf.intValue() == 0) {
                            return 2;
                        }
                        numValueOf.intValue();
                        return 1;
                    }
                    return 1;
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        View view3 = this.rootView;
        if (view3 != null && (duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.khv)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS18S0200000_4(this, duxButton, 315));
        } else {
            duxButton = null;
        }
        this.commitBtn = duxButton;
    }

    private final void initReason() {
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdFeedbackCategoryTag> adNewFeedbackTags;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags;
        AwemeRawAd awemeRawAdLIZIZ3;
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags2;
        AwemeRawAd awemeRawAdLIZIZ4;
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags3;
        ArrayList arrayList = new ArrayList();
        AdFeedbackTag adFeedbackTag = new AdFeedbackTag();
        adFeedbackTag.setName("喜欢原因");
        adFeedbackTag.setIcon(Integer.valueOf(R.drawable.__res_0x7f08139e));
        arrayList.add(adFeedbackTag);
        this.positiveReasons = arrayList;
        ArrayList arrayList2 = new ArrayList();
        AdFeedbackTag adFeedbackTag2 = new AdFeedbackTag();
        adFeedbackTag2.setName("我不想看");
        adFeedbackTag2.setIcon(Integer.valueOf(R.drawable.__res_0x7f08139d));
        Aweme aweme = this.aweme;
        Integer numValueOf2 = null;
        if (aweme != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adFeedbackCategoryTags3 = awemeRawAdLIZIZ4.getAdFeedbackCategoryTags()) != null) {
            numValueOf = Integer.valueOf(adFeedbackCategoryTags3.size());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) > 0) {
            arrayList2.add(adFeedbackTag2);
        }
        Aweme aweme2 = this.aweme;
        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (adFeedbackCategoryTags2 = awemeRawAdLIZIZ3.getAdFeedbackCategoryTags()) != null) {
            for (AdFeedbackTag adFeedbackTag3 : adFeedbackCategoryTags2) {
                if (!adFeedbackTag3.isPositive()) {
                    arrayList2.add(adFeedbackTag3);
                }
            }
        }
        AdFeedbackTag adFeedbackTag4 = new AdFeedbackTag();
        Aweme aweme3 = this.aweme;
        if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (adFeedbackCategoryTags = awemeRawAdLIZIZ2.getAdFeedbackCategoryTags()) != null) {
            numValueOf2 = Integer.valueOf(adFeedbackCategoryTags.size());
        }
        if (C0G0D.LJI(numValueOf2) == 0) {
            adFeedbackTag4.setName("广告反馈");
        } else {
            adFeedbackTag4.setName("反馈内容问题");
        }
        adFeedbackTag4.setIcon(Integer.valueOf(R.drawable.__res_0x7f0813a0));
        arrayList2.add(adFeedbackTag4);
        this.negativeReasons = arrayList2;
        Aweme aweme4 = this.aweme;
        if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (adNewFeedbackTags = awemeRawAdLIZIZ.getAdNewFeedbackTags()) != null) {
            for (AdFeedbackTag adFeedbackTag5 : adNewFeedbackTags) {
                if (!adFeedbackTag5.isPositive()) {
                    this.negativeReasons.add(adFeedbackTag5);
                } else {
                    this.positiveReasons.add(adFeedbackTag5);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        initPanel();
        initReason();
        bindView();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.ArrayList] */
    public final void requestAdFeedback(final boolean z, List<? extends AdFeedbackTag> list) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? arrayList = new ArrayList(list);
        objectRef.element = arrayList;
        if (arrayList.isEmpty()) {
            LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
            Aweme aweme = this.aweme;
            longPressPanelUtils.getClass();
            if (LongPressPanelUtils.LJIILIIL(aweme) && SearchAdCCrRefineExperiment.LIZ() && StringsKt__StringsJVMKt.equals$default(this.tag, "result_ad", false, 2, null)) {
                ?? arrayList2 = new ArrayList();
                objectRef.element = arrayList2;
                AdFeedbackTag adFeedbackTag = new AdFeedbackTag();
                adFeedbackTag.setId("4:3");
                adFeedbackTag.setPositive(-1);
                adFeedbackTag.setName("不感兴趣");
                arrayList2.add(adFeedbackTag);
            }
        }
        Task.callInBackground(new Callable() { // from class: X.0YqK
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AwemeRawAd awemeRawAdLIZIZ;
                Aweme aweme2 = this.a.aweme;
                if (aweme2 != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                boolean z2 = z;
                ArrayList<AdFeedbackTag> arrayList3 = objectRef.element;
                SearchLikeFeedbackDialog searchLikeFeedbackDialog = this.a;
                Aweme aweme3 = searchLikeFeedbackDialog.aweme;
                String str = searchLikeFeedbackDialog.tag;
                if (str == null) {
                    str = "draw_ad";
                }
                return HardAdFeedbackMobHelper.requestAdFeedback$default(awemeRawAdLIZIZ, z2, arrayList3, aweme3, "share_sign", str, false, 64, null);
            }
        }).continueWith(new Continuation() { // from class: X.0YqJ
            @Override // bolts.Continuation
            public final Object then(Task task) {
                String creativeIdStr;
                AwemeRawAd awemeRawAdLIZIZ;
                if (task != null && !TextUtils.isEmpty((CharSequence) task.getResult())) {
                    Aweme aweme2 = this.a.aweme;
                    if (aweme2 != null) {
                        aweme2.hasSubmitAdFeedback = true;
                    }
                    if (!z) {
                        EventBusWrapper.post(new DeleteAwemeEvent(aweme2, "general_search", "hardad-feedback.submit"));
                        int i = C0YQR.LIZ;
                        Aweme aweme3 = this.a.aweme;
                        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                        } else {
                            creativeIdStr = null;
                        }
                        EventBusWrapper.post(new C887990Ylm(i, creativeIdStr, null, false, this.a.aweme, null, null, 96));
                        if (SearchAdCCrRefineExperiment.LIZ()) {
                            SearchAdCCRServiceImpl.LIZ().handleAdCcrFromLongClick(this.a.aweme, objectRef.element);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.rootView = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2fa2, (ViewGroup) null);
        Context context = getContext();
        if (context != null) {
            try {
                View view = this.rootView;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709be)));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.w.sea451", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        return this.rootView;
    }

    public final void show(FragmentManager fragmentManager, Aweme aweme, String channel, String str) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.aweme = aweme;
        this.channel = channel;
        this.tag = str;
        show(fragmentManager, "SearchLikeFeedbackDialog");
    }
}
