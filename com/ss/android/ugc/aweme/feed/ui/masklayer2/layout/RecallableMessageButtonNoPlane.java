package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.C0XNL;
import X.C1083310eBi;
import X.C1848030y58;
import X.InterfaceC1083010eBE;
import X.InterfaceC1083190eBW;
import Y.ACListenerS61S0100000_24;
import Y.AConsumerS111S0100000_24;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS5S0203000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RecallableMessageButtonNoPlane extends AbsRecallableMessageButton {
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f10115m;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton
    public int getLayoutId() {
        return R.layout.__res_0x7f0d09a4;
    }

    public final void setOnClickMessageSendListener(InterfaceC1083190eBW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final boolean LIZJ() {
        String str;
        OptionAction optionAction;
        C1083310eBi mIMContactItem = getMIMContactItem();
        if (mIMContactItem != null && (optionAction = mIMContactItem.b) != null) {
            str = optionAction.d;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "long_press");
    }

    public final void LJ() {
        TextView textView = this.l;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(1.0f);
            textView.getBackground().setAlpha(255);
        }
    }

    public final void LIZLLL() {
        FragmentActivity fragmentActivity;
        IMContact mContact;
        OptionAction optionAction;
        String authorUid;
        int mMessageButtonCurrentState = getMMessageButtonCurrentState();
        if (mMessageButtonCurrentState != 0) {
            String aid = null;
            if (mMessageButtonCurrentState != 1) {
                if (mMessageButtonCurrentState == 3) {
                    InterfaceC1083010eBE mContactSelectListener = getMContactSelectListener();
                    if (mContactSelectListener != null) {
                        mContactSelectListener.closeDialog();
                    }
                    Context context = getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
                    Context baseContext = ((ContextWrapper) context).getBaseContext();
                    if (baseContext instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) baseContext;
                    } else {
                        fragmentActivity = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str = "click_share_button";
                    if (this.j && !LIZJ()) {
                        linkedHashMap.put("enter_method", "click_share_button");
                    } else {
                        linkedHashMap.put("enter_method", "long_press");
                    }
                    C1083310eBi mIMContactItem = getMIMContactItem();
                    if (mIMContactItem != null && (optionAction = mIMContactItem.b) != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Aweme aweme = optionAction.b;
                        if (aweme != null) {
                            authorUid = aweme.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                        eventMapBuilderNewBuilder.appendParam("enter_from", optionAction.c);
                        Aweme aweme2 = optionAction.b;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        if (LIZJ()) {
                            str = "long_press";
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_method", str);
                        eventMapBuilderNewBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(getContext(), optionAction.c, optionAction.b));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_postscript", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.RecallableMessageButtonNoPlane", "com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.RecallableMessageButtonNoPlane", "mobClickPostScript", "()V", "0");
                    }
                    if (fragmentActivity != null && getMAweme() != null && (mContact = getMContact()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(' ');
                        sb.append(mContact.getDisplayName());
                        sb.append(' ');
                        String strRelease = StringBuilderCache.release(sb);
                        String string = ResUtilKt.getString(R.string.__res_0x7f111b22);
                        String string2 = ResUtilKt.getString(R.string.__res_0x7f111b20);
                        String string3 = ResUtilKt.getString(R.string.__res_0x7f117ac1);
                        UrlModel displayAvatar = mContact.getDisplayAvatar();
                        IExternalShareService shareService = IMProxy.get().getShareService();
                        C1848030y58 c1848030y58 = new C1848030y58(null, strRelease, displayAvatar, string, string2);
                        c1848030y58.LIZJ.LIZJ = 3;
                        c1848030y58.LIZIZ.setEditHintStr(string3);
                        shareService.LJJLIIIJILLIZJL(fragmentActivity, c1848030y58, mContact, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.RecallableMessageButtonNoPlane$openFastCommentPanel$1$1$2
                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareFailed(SharePackage sharePackage) {
                                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                                DmtToast.makeNeutralToast(this.this$0.getContext(), R.string.__res_0x7f111c28).show();
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareSuccess(SharePackage sharePackage, boolean z) {
                                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                                DmtToast.makeNeutralToast(this.this$0.getContext(), R.string.__res_0x7f111b21).show();
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            LIZIZ();
            Disposable mLimitedTimeStateDisposable = getMLimitedTimeStateDisposable();
            if (mLimitedTimeStateDisposable != null && (!mLimitedTimeStateDisposable.isDisposed())) {
                mLimitedTimeStateDisposable.dispose();
            }
            LJFF(0);
            InterfaceC1083010eBE mContactSelectListener2 = getMContactSelectListener();
            if (mContactSelectListener2 == null) {
                return;
            }
            mContactSelectListener2.onDeselect(getMContact());
            return;
        }
        InterfaceC1083010eBE mContactSelectListener3 = getMContactSelectListener();
        if (mContactSelectListener3 != null) {
            mContactSelectListener3.onSelect(getMContact());
        }
        if (this.j) {
            if (this.f10115m) {
                LJ();
                LJFF(3);
                return;
            } else {
                LJFF(2);
                return;
            }
        }
        LJFF(2);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.RecallableMessageButtonNoPlane", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_RecallableMessageButtonNoPlane_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton
    public void setStateDirectly(int i) {
        int i2;
        int i3;
        int mSentDescResId = 0;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    i2 = 0;
                } else {
                    i2 = R.drawable.__res_0x7f081300;
                    mSentDescResId = R.string.__res_0x7f111b20;
                    i3 = R.color.__res_0x7f060156;
                }
            } else {
                i2 = R.drawable.__res_0x7f081303;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i3 = 0;
                    } else {
                        mSentDescResId = R.string.__res_0x7f111b20;
                        i3 = R.color.__res_0x7f060156;
                    }
                } else {
                    if (getMSentDescResId() == 0) {
                        mSentDescResId = R.string.__res_0x7f1157d6;
                    } else {
                        mSentDescResId = getMSentDescResId();
                    }
                    if (this.j) {
                        i3 = R.color.TextReverse3;
                    } else {
                        i3 = R.color.__res_0x7f060192;
                    }
                }
            } else {
                mSentDescResId = R.string.__res_0x7f117380;
                i3 = R.color.TextReverse2;
            }
        } else {
            i2 = R.drawable.__res_0x7f0812fc;
            mSentDescResId = R.string.__res_0x7f11811e;
            i3 = R.color.ConstTextInverse;
        }
        setMMessageButtonCurrentState(i);
        TextView textView = this.l;
        if (textView != null) {
            textView.setBackgroundResource(i2);
            textView.setText(textView.getContext().getResources().getString(mSentDescResId));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), i3));
        }
    }

    public final void LJFF(int i) {
        int i2;
        int i3;
        int mSentDescResId;
        LJ();
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    i2 = 0;
                } else {
                    i2 = R.drawable.__res_0x7f081300;
                    LJI(i2, R.string.__res_0x7f111b20, R.color.__res_0x7f060156);
                }
            } else {
                i2 = R.drawable.__res_0x7f081303;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        LJI(i2, R.string.__res_0x7f111b20, R.color.__res_0x7f060156);
                    }
                } else {
                    if (this.j) {
                        i3 = R.color.TextReverse3;
                    } else {
                        i3 = R.color.__res_0x7f060192;
                    }
                    if (getMSentDescResId() == 0) {
                        mSentDescResId = R.string.__res_0x7f1157d6;
                    } else {
                        mSentDescResId = getMSentDescResId();
                    }
                    LJI(i2, mSentDescResId, i3);
                }
            } else {
                LJI(i2, R.string.__res_0x7f117380, R.color.TextReverse2);
                setMLimitedTimeStateDisposable(Observable.timer(getMIntermediateStateDuration(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 497), 45)));
            }
        } else {
            LJI(R.drawable.__res_0x7f0812fc, R.string.__res_0x7f11811e, R.color.ConstTextInverse);
        }
        setMMessageButtonCurrentState(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecallableMessageButtonNoPlane(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10115m = ShareExtServiceImpl.LJJIJL().LJIJ();
        View.inflate(context, getLayoutId(), this);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k47);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS61S0100000_24(this, 85));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS630S0100000_24(this, 17));
    }

    public final void LJI(int i, int i2, int i3) {
        TextView textView = this.l;
        if (textView != null) {
            AbsRecallableMessageButton.LIZ(0.0f, textView, new ALambdaS5S0203000_24(textView, i, i2, i3, this, 0));
        }
    }
}
