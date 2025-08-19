package com.ss.android.ugc.aweme.following.qa.anchor;

import X.C1289540jYL;
import X.C1540170q4a;
import X.C1972707hK;
import X.C543870LEo;
import X.C550590Lbq;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class QuestionAnchor extends BaseFeedsAnchor {
    public final VideoItemParams A;
    public final Activity x;
    public final String y;
    public final OnShowHeightChangeListener z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJI(), "com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor", "com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    public final JSONObject LJJI() {
        String strOptString;
        String authorUid;
        String aid;
        JSONObject jSONObject = this.f8671m;
        String str = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZIZ("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
        Aweme aweme = this.l;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1289540jYL.LIZIZ("author_id", authorUid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        c1289540jYL.LIZIZ("group_id", aid);
        String str2 = this.y;
        if (str2 != null) {
            str = str2;
        }
        c1289540jYL.LIZIZ("enter_from", str);
        c1289540jYL.LIZIZ("anchor_type", "13042");
        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "build(...)");
        return jSONObjectLIZJ;
    }

    public final void LJJIFFI() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        VideoItemParams videoItemParams = this.A;
        Aweme aweme4 = null;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            FeedPlayerContext feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
            VideoItemParams videoItemParams2 = this.A;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            } else {
                aweme = null;
            }
            if (feedPlayerContext.LJIJI(aweme)) {
                FeedPlayerContext feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext();
                VideoItemParams videoItemParams3 = this.A;
                if (videoItemParams3 != null) {
                    aweme4 = videoItemParams3.getAweme();
                }
                feedPlayerContext2.LJJIL(aweme4);
                return;
            }
            FeedPlayerContext feedPlayerContext3 = interfaceC1659530tB6.feedPlayerContext();
            VideoItemParams videoItemParams4 = this.A;
            if (videoItemParams4 != null) {
                aweme2 = videoItemParams4.getAweme();
            } else {
                aweme2 = null;
            }
            if (!feedPlayerContext3.LJIL(aweme2)) {
                return;
            }
            FeedPlayerContext feedPlayerContext4 = interfaceC1659530tB6.feedPlayerContext();
            VideoItemParams videoItemParams5 = this.A;
            if (videoItemParams5 != null) {
                aweme3 = videoItemParams5.getAweme();
            } else {
                aweme3 = null;
            }
            feedPlayerContext4.LJJIJL(aweme3, true, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJI(), "com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor", "com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        AnchorInfo anchorInfo;
        String openUrl;
        boolean z;
        boolean z2;
        final FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager;
        Object objCreateFailure;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        super.onClick(view);
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(openUrl);
            sb.append("&enter_from=");
            sb.append(this.y);
            sb.append("&enter_method=anchor");
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject = this.f8671m;
            boolean zLJIJJLI = false;
            if (jSONObject != null && (JSONObjectProtectorUtils.getString(jSONObject, "enter_from").equals("message") || JSONObjectProtectorUtils.getString(jSONObject, "enter_method").equals("click_comment_icon"))) {
                z = true;
            } else {
                z = false;
            }
            JSONObject jSONObject2 = this.f8671m;
            if (jSONObject2 != null && TextUtils.equals(jSONObject2.optString("is_photo"), "0") && TextUtils.equals(jSONObject2.optString("enter_method"), "click_label")) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                Activity activity = this.x;
                final OnShowHeightChangeListener onShowHeightChangeListener = this.z;
                if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                    Uri uri = Uri.parse(strRelease);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    final PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uri, new Bundle(), fragmentActivity);
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    VideoItemParams videoItemParams = this.A;
                    if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        zLJIJJLI = feedPlayerContext.LJIJJLI(this.A.getAweme());
                    }
                    booleanRef.element = zLJIJJLI;
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    Activity activity2 = this.x;
                    if ((activity2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activity2) != null && (supportFragmentManager = fragmentActivity2.getSupportFragmentManager()) != null) {
                        try {
                            C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
                            C543870LEo c543870LEo = new C543870LEo();
                            c1540170q4a.getClass();
                            final AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, c543870LEo, QuestionAnswerAnchorPanel.class);
                            final float height = popupFragmentConfig.getHeight();
                            absPopupFragmentLIZ.addPopupDragCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e77
                                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                public final void onBottomSheetDismissed() {
                                    String aid;
                                    if (booleanRef2.element) {
                                        return;
                                    }
                                    DialogShowingManager.Companion.getInstance(fragmentActivity).setQuestionAnchorDialogShowing(false);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    Aweme aweme2 = this.l;
                                    String requestId = null;
                                    if (aweme2 != null) {
                                        aid = aweme2.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    sb2.append(aid);
                                    Aweme aweme3 = this.l;
                                    if (aweme3 != null) {
                                        requestId = aweme3.getRequestId();
                                    }
                                    sb2.append(requestId);
                                    C1080480e79.LIZ(StringBuilderCache.release(sb2), false);
                                    if (booleanRef.element) {
                                        this.LJJIFFI();
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                public final void onEnterInProgressUpdate(float f) {
                                    float f2 = height;
                                    float f3 = f * f2;
                                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                                    if (onShowHeightChangeListener2 != null) {
                                        onShowHeightChangeListener2.onShowHeightChange(f3, f2);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                public final void onExitOutProgressUpdate(float f) {
                                    if (booleanRef2.element) {
                                        return;
                                    }
                                    float f2 = height;
                                    float f3 = (1 - f) * f2;
                                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                                    if (onShowHeightChangeListener2 != null) {
                                        onShowHeightChangeListener2.onShowHeightChange(f3, f2);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                public final void onSlide(View bottomSheet, final float f) {
                                    float screenHeight;
                                    BulletCardView bulletCardView;
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    boolean z3 = true;
                                    if (f > 0.0f) {
                                        screenHeight = height + ((popupFragmentConfig.getScreenHeight() - height) * f);
                                    } else {
                                        screenHeight = height * (1 + f);
                                    }
                                    Ref.BooleanRef booleanRef3 = booleanRef2;
                                    if (screenHeight != 0.0f) {
                                        z3 = false;
                                    }
                                    booleanRef3.element = z3;
                                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                                    if (onShowHeightChangeListener2 != null) {
                                        onShowHeightChangeListener2.onShowHeightChange(screenHeight, height);
                                    }
                                    View popupContentView = absPopupFragmentLIZ.getPopupContentView();
                                    if ((popupContentView instanceof BulletContainerView) && (bulletCardView = (BulletCardView) popupContentView) != null) {
                                        final PopupFragmentConfig popupFragmentConfig2 = popupFragmentConfig;
                                        bulletCardView.onEvent(new IEvent(f, popupFragmentConfig2) { // from class: X.0e78
                                            public final JSONObject LIZ;

                                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                            public final String getName() {
                                                return "popup_slide_offset";
                                            }

                                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                            public final Object getParams() {
                                                return this.LIZ;
                                            }

                                            {
                                                JSONObject jSONObject3 = new JSONObject();
                                                jSONObject3.put("offset", Float.valueOf(popupFragmentConfig2.getScreenHeight() * f));
                                                jSONObject3.put("percent", Float.valueOf(f));
                                                this.LIZ = jSONObject3;
                                            }
                                        });
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                public final void onStateChanged(View bottomSheet, int i) {
                                    String aid;
                                    QuestionAnchor questionAnchor;
                                    VideoItemParams videoItemParams2;
                                    InterfaceC1659530tB6 interfaceC1659530tB62;
                                    InterfaceC1659530tB6 interfaceC1659530tB63;
                                    FeedPlayerContext feedPlayerContext2;
                                    String aid2;
                                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    boolean zLJIJJLI2 = false;
                                    String requestId = null;
                                    if (i != 3) {
                                        if (i != 4 && i != 5) {
                                            return;
                                        }
                                        DialogShowingManager.Companion.getInstance(fragmentActivity).setQuestionAnchorDialogShowing(false);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        Aweme aweme2 = this.l;
                                        if (aweme2 != null) {
                                            aid2 = aweme2.getAid();
                                        } else {
                                            aid2 = null;
                                        }
                                        sb2.append(aid2);
                                        Aweme aweme3 = this.l;
                                        if (aweme3 != null) {
                                            requestId = aweme3.getRequestId();
                                        }
                                        sb2.append(requestId);
                                        C1080480e79.LIZ(StringBuilderCache.release(sb2), false);
                                        if (!booleanRef.element) {
                                            return;
                                        }
                                        this.LJJIFFI();
                                        return;
                                    }
                                    Ref.BooleanRef booleanRef3 = booleanRef;
                                    QuestionAnchor questionAnchor2 = this;
                                    VideoItemParams videoItemParams3 = questionAnchor2.A;
                                    if (videoItemParams3 != null && (interfaceC1659530tB63 = videoItemParams3.mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB63.feedPlayerContext()) != null) {
                                        zLJIJJLI2 = feedPlayerContext2.LJIJJLI(questionAnchor2.A.getAweme());
                                    }
                                    booleanRef3.element = zLJIJJLI2;
                                    DialogShowingManager.Companion.getInstance(fragmentActivity).setQuestionAnchorDialogShowing(true);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    Aweme aweme4 = this.l;
                                    if (aweme4 != null) {
                                        aid = aweme4.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    sb3.append(aid);
                                    Aweme aweme5 = this.l;
                                    if (aweme5 != null) {
                                        requestId = aweme5.getRequestId();
                                    }
                                    sb3.append(requestId);
                                    C1080480e79.LIZ(StringBuilderCache.release(sb3), true);
                                    if (!booleanRef.element || (videoItemParams2 = (questionAnchor = this).A) == null || (interfaceC1659530tB62 = videoItemParams2.mFeedContext) == null || !interfaceC1659530tB62.feedPlayerContext().LJIJJLI(questionAnchor.A.getAweme())) {
                                        return;
                                    }
                                    interfaceC1659530tB62.feedPlayerContext().LJJIJIL(questionAnchor.A.getAweme(), true);
                                }
                            });
                            absPopupFragmentLIZ.show(supportFragmentManager, "QaAnchor");
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.qa.an.que5", "spopfr", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1873isSuccessimpl(objCreateFailure);
                        return;
                    }
                    return;
                }
                return;
            }
            C550590Lbq.LIZ.LJI(this.x, strRelease);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionAnchor(ViewGroup parent, Activity activity, String str, OnShowHeightChangeListener onShowHeightChangeListener, VideoItemParams videoItemParams) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
        this.y = str;
        this.z = onShowHeightChangeListener;
        this.A = videoItemParams;
    }
}
