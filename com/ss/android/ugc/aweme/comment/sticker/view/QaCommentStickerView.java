package com.ss.android.ugc.aweme.comment.sticker.view;

import X.AbstractC740430SuM;
import X.C0R66;
import X.C0SWV;
import X.C0TIK;
import X.C0TMS;
import X.C0XNL;
import X.C1680520tix;
import X.C2308881FJb;
import X.C2317371Fga;
import X.C421590GYg;
import X.C742990SyU;
import X.HandlerC285110Azi;
import X.InterfaceC2308961FJj;
import X.InterfaceC2308971FJk;
import X.InterfaceC726530SVc;
import X.InterfaceC726910SWo;
import X.InterfaceC742960SyR;
import X.InterfaceC743140Syj;
import Y.AConsumerS137S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.reply.comment.api.QaReplyAuthorListApi;
import com.ss.android.ugc.aweme.sticker.reply.comment.view.QAStickerContentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class QaCommentStickerView extends LinearLayout implements C0SWV<C2308881FJb>, InterfaceC726910SWo, InterfaceC742960SyR {
    public View a;
    public InterfaceC2308961FJj b;
    public CommentVideoModel c;
    public final HandlerC285110Azi d;
    public boolean e;
    public InterfaceC743140Syj f;
    public final QAStickerContentView g;
    public final Lazy h;

    public void setController(InterfaceC2308971FJk controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    public void setPlayPosition(long j) {
    }

    @Override // X.InterfaceC742960SyR
    public final boolean LIZ() {
        return this.e;
    }

    public final CommentVideoModel getData() {
        return this.c;
    }

    private final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.h.getValue();
    }

    public final View getRoot() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getCompositeDisposable().clear();
    }

    @Override // X.C0SWV
    public final int LJFF() {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final int getStartTime() {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final InterfaceC726530SVc LJIIIIZZ() {
        CommentVideoModel commentVideoModel;
        InteractStickerStruct interactStickerStruct;
        InteractStickerStruct interactStickerStructLLD;
        if (this.c == null) {
            this.c = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, 0, null, null, 0, false, "", "", 0, null, null, null, -1, 0, null);
        }
        CommentVideoModel commentVideoModel2 = this.c;
        if (commentVideoModel2 == null) {
            commentVideoModel = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, 0, null, null, 0, false, "", "", 0, null, null, null, -1, 0, null);
        } else {
            commentVideoModel = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, commentVideoModel2.getType(), commentVideoModel2.getTitle(), commentVideoModel2.getCoverImage(), commentVideoModel2.getAwemeType(), commentVideoModel2.getPublishInCommentPanel(), "", "", 0, null, null, null, -1, 0, null);
            commentVideoModel.setStartTime(commentVideoModel2.getStartTime());
            commentVideoModel.setEndTime(commentVideoModel2.getEndTime());
        }
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null && (interactStickerStructLLD = interfaceC2308961FJj.LLD()) != null) {
            interactStickerStruct = new InteractStickerStruct();
            interactStickerStruct.setType(interactStickerStructLLD.getType());
            interactStickerStruct.setIndex(interactStickerStructLLD.getIndex());
            interactStickerStruct.setAttr(interactStickerStructLLD.getAttr());
            interactStickerStruct.setTrackList(interactStickerStructLLD.getTrackList());
        } else {
            interactStickerStruct = new InteractStickerStruct();
        }
        return new C2308881FJb(commentVideoModel, interactStickerStruct);
    }

    public void setDumpData(InterfaceC2308961FJj dumpData) {
        Intrinsics.checkNotNullParameter(dumpData, "dumpData");
        this.b = dumpData;
    }

    public final void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.a = view;
    }

    @Override // X.C0SX1
    public void setAlpha(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        LJ(f, false);
    }

    @Override // X.InterfaceC726910SWo
    public void setEndTime(int i) {
        CommentVideoModel data = getData();
        if (data != null) {
            data.setEndTime(i);
        }
    }

    @Override // X.InterfaceC726910SWo
    public void setStartTime(int i) {
        CommentVideoModel data = getData();
        if (data != null) {
            data.setStartTime(i);
        }
    }

    public final void setStyle(int i) {
        if (i >= 0 && i < 3) {
            this.g.setStyle(i);
        }
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
    }

    @Override // X.C0SWV
    public final int LJII(int i) {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
    }

    @Override // X.InterfaceC742960SyR
    public void setTouching(boolean z) {
        if (z == this.e) {
            return;
        }
        this.e = z;
        if (!z) {
            SystemClock.elapsedRealtime();
            this.d.postDelayed(new Runnable() { // from class: X.1FJg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            }, 1000L);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.st.v.QaCommentStickerView", "com_ss_android_ugc_aweme_comment_sticker_view_QaCommentStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC726910SWo
    public final void LJ(float f, boolean z) {
        setAlpha(0.7f);
    }

    @Override // X.InterfaceC742960SyR
    public final void LIZLLL(CommentVideoModel commentVideoModel, C742990SyU c742990SyU) {
        String commentId;
        setVisibility(4);
        LJI(commentVideoModel, c742990SyU);
        if (commentVideoModel != null) {
            List<ReplyAuthorInfo> questionReplyAuthorList = commentVideoModel.getQuestionReplyAuthorList();
            if ((questionReplyAuthorList == null || questionReplyAuthorList.isEmpty()) && (commentId = commentVideoModel.getCommentId()) != null) {
                QaReplyAuthorListApi.LIZ.getClass();
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(QaReplyAuthorListApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                Disposable disposableSubscribe = ((QaReplyAuthorListApi) objCreate).getQuestionReplyAuthorList(commentId, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 115), 28), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(281), 28));
                Intrinsics.checkNotNull(disposableSubscribe);
                getCompositeDisposable().add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QaCommentStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        QAStickerContentView qAStickerContentView = new QAStickerContentView(context);
        this.g = qAStickerContentView;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(293));
        setRoot(qAStickerContentView);
        addView(qAStickerContentView);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        gradientDrawable.setAlpha(204);
        float fDip2Px = UIUtils.dip2Px(16.0f);
        gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
        setBackground(gradientDrawable);
        setOrientation(0);
        setVisibility(8);
        qAStickerContentView.setBottomLayoutState(false);
        Activity activityLIZ = C421590GYg.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LJI(this, (ComponentActivity) activityLIZ));
        QmiHandler.setName2(handlerC285110Azi, "QaCommentStickerView_<init>_handler");
        this.d = handlerC285110Azi;
    }

    public final void LJI(CommentVideoModel commentVideoModel, InterfaceC743140Syj interfaceC743140Syj) {
        List<ReplyAuthorInfo> questionReplyAuthorList;
        boolean z;
        String commentMsg;
        UrlModel animateUrl;
        boolean z2;
        CommentVideoModel commentVideoModel2;
        InterfaceC743140Syj interfaceC743140Syj2;
        String commentMsg2;
        Emoji emoji;
        String userName;
        String uid;
        UrlModel urlModel;
        UrlModel avatarThumb;
        this.c = commentVideoModel;
        this.f = interfaceC743140Syj;
        QAStickerContentView qAStickerContentView = this.g;
        ArrayList arrayList = new ArrayList();
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && (avatarThumb = currentUser.getAvatarThumb()) != null) {
            arrayList.add(new C1680520tix(avatarThumb));
        }
        String commentMsg3 = null;
        if (commentVideoModel != null) {
            questionReplyAuthorList = commentVideoModel.getQuestionReplyAuthorList();
        } else {
            questionReplyAuthorList = null;
        }
        if (questionReplyAuthorList != null && !questionReplyAuthorList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (!z) {
            for (ReplyAuthorInfo replyAuthorInfo : questionReplyAuthorList) {
                if (arrayList.size() < 4) {
                    String strValueOf = String.valueOf(replyAuthorInfo.id);
                    C0TIK currentUser2 = C2317371Fga.LJIJI.getCurrentUser();
                    if (currentUser2 != null) {
                        uid = currentUser2.getUid();
                    } else {
                        uid = null;
                    }
                    if (!Intrinsics.areEqual(strValueOf, uid) && (urlModel = replyAuthorInfo.avatar) != null) {
                        arrayList.add(new C1680520tix(urlModel));
                    }
                }
            }
            if (commentVideoModel.getTotalReplyCount() > arrayList.size()) {
                long totalReplyCount = commentVideoModel.getTotalReplyCount() - arrayList.size();
                qAStickerContentView.getClass();
                qAStickerContentView.setAvatarRightText(QAStickerContentView.LIZ(totalReplyCount));
            } else {
                qAStickerContentView.setAvatarRightText("");
            }
        }
        if (arrayList.size() == 1) {
            arrayList.add(new C1680520tix());
        }
        this.g.setAvatarImages(arrayList);
        if (arrayList.size() > 0 && qAStickerContentView.getAvatarListVisibility()) {
            qAStickerContentView.LJII(true);
        } else {
            qAStickerContentView.LJII(false);
        }
        QAStickerContentView qAStickerContentView2 = this.g;
        if (commentVideoModel != null && (userName = commentVideoModel.getUserName()) != null) {
            str = userName;
        }
        qAStickerContentView.setTopText(qAStickerContentView2.LJ(str));
        QAStickerContentView qAStickerContentView3 = this.g;
        CommentVideoModel commentVideoModel3 = this.c;
        if (commentVideoModel3 != null) {
            commentMsg = commentVideoModel3.getCommentMsg();
        } else {
            commentMsg = null;
        }
        qAStickerContentView3.setCommentMsg(commentMsg);
        QAStickerContentView qAStickerContentView4 = this.g;
        CommentVideoModel commentVideoModel4 = this.c;
        if (commentVideoModel4 != null && (emoji = commentVideoModel4.getEmoji()) != null) {
            animateUrl = emoji.getAnimateUrl();
        } else {
            animateUrl = null;
        }
        CommentVideoModel commentVideoModel5 = this.c;
        if (commentVideoModel5 != null && (commentMsg2 = commentVideoModel5.getCommentMsg()) != null && !StringsKt__StringsKt.isBlank(commentMsg2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        qAStickerContentView4.LJFF(animateUrl, false, !z2);
        Context context = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strLIZLLL = qAStickerContentView.LIZLLL(context);
        Context context2 = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableLIZJ = qAStickerContentView.LIZJ(context2);
        Context context3 = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        qAStickerContentView.LJI(qAStickerContentView.LIZIZ(context3), drawableLIZJ, strLIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1FJW
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getRoot().getWidth() > 0 && this.a.g.getMsgTextView().getLineCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    InterfaceC743140Syj interfaceC743140Syj3 = this.a.f;
                    if (interfaceC743140Syj3 != null) {
                        interfaceC743140Syj3.LIZ();
                    }
                }
            }
        });
        CommentVideoModel commentVideoModel6 = this.c;
        if (commentVideoModel6 != null) {
            commentMsg3 = commentVideoModel6.getCommentMsg();
        }
        if (TextUtils.isEmpty(commentMsg3) && (commentVideoModel2 = this.c) != null && commentVideoModel2.isCommentType() && (interfaceC743140Syj2 = this.f) != null) {
            interfaceC743140Syj2.LIZ();
        }
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        InteractStickerStruct interactStickerStructLLD;
        int endTime;
        int startTime;
        C2308881FJb stickerData = (C2308881FJb) interfaceC726530SVc;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        CommentVideoModel commentVideoModel = this.c;
        if (commentVideoModel != null) {
            CommentVideoModel commentVideoModel2 = stickerData.a;
            if (commentVideoModel2 != null) {
                startTime = commentVideoModel2.getStartTime();
            } else {
                startTime = 0;
            }
            commentVideoModel.setStartTime(startTime);
        }
        CommentVideoModel commentVideoModel3 = this.c;
        if (commentVideoModel3 != null) {
            CommentVideoModel commentVideoModel4 = stickerData.a;
            if (commentVideoModel4 != null) {
                endTime = commentVideoModel4.getEndTime();
            } else {
                endTime = 0;
            }
            commentVideoModel3.setEndTime(endTime);
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(stickerData.b);
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null) {
            interactStickerStructLLD = interfaceC2308961FJj.LLD();
        } else {
            interactStickerStructLLD = null;
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ2 = C0TMS.LJ(interactStickerStructLLD);
        if (normalTrackTimeStampLJ != null && normalTrackTimeStampLJ2 != null) {
            normalTrackTimeStampLJ.setRotation(normalTrackTimeStampLJ.getRotation() - normalTrackTimeStampLJ2.getRotation());
            if (!Intrinsics.areEqual(normalTrackTimeStampLJ2.getScale(), 0.0f)) {
                float fFloatValue = normalTrackTimeStampLJ.getScale().floatValue();
                Float scale = normalTrackTimeStampLJ2.getScale();
                Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                normalTrackTimeStampLJ.setScale(Float.valueOf(fFloatValue / scale.floatValue()));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(normalTrackTimeStampLJ);
            String json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList);
            InteractStickerStruct interactStickerStruct = stickerData.b;
            if (interactStickerStruct != null) {
                interactStickerStruct.setTrackList(json);
            }
            InterfaceC2308961FJj interfaceC2308961FJj2 = this.b;
            if (interfaceC2308961FJj2 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj2).LJIILL(false);
            }
            InterfaceC2308961FJj interfaceC2308961FJj3 = this.b;
            if (interfaceC2308961FJj3 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj3).LJIILJJIL(stickerData.b, Boolean.FALSE);
            }
            InterfaceC2308961FJj interfaceC2308961FJj4 = this.b;
            if (interfaceC2308961FJj4 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj4).LJIILL(true);
            }
        }
    }
}
