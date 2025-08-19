package com.ss.android.ugc.aweme.sticker.live;

import X.AbstractC946250ace;
import X.C00ER;
import X.C0G08;
import X.C0HDD;
import X.C0M4T;
import X.C0XNL;
import X.C1338990kq6;
import X.C1665280tKN;
import X.C1665620tKv;
import X.C20841816aL;
import X.C946230acc;
import X.C946240acd;
import X.C946260acf;
import X.C946270acg;
import X.InterfaceC1665500tKj;
import X.InterfaceC946280ach;
import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.appointment.LiveAppointmentStatusHelper;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.AppointmentSubscribeList;
import com.ss.android.ugc.aweme.feed.model.live.AppointmentUserItem;
import com.ss.android.ugc.aweme.feed.sticker.LiveStickerClickAreaExperiment;
import com.ss.android.ugc.aweme.feed.sticker.LiveStickerUIExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse;
import com.ss.android.ugc.aweme.others.LiveNotice;
import com.ss.android.ugc.aweme.others.LiveNoticeSubscribeResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LiveInteractStickerView extends ConstraintLayout implements InterfaceC1665500tKj {
    public View A;
    public View B;
    public View C;
    public Group D;
    public Group E;
    public View F;
    public final LiveNotice G;
    public Disposable H;
    public AbstractC946250ace I;

    /* renamed from: J, reason: collision with root package name */
    public final C946230acc f12782J;
    public InteractStickerStruct a;
    public InteractSceneType b;
    public LiveNoticeStruct c;
    public InteractStickerParams d;
    public Aweme e;
    public final boolean f;
    public final Lazy g;
    public AppointmentSubscribeList h;
    public ConstraintLayout i;
    public DmtTextView j;
    public LottieAnimationView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f12783m;
    public LinearLayout n;
    public DmtTextView o;
    public ConstraintLayout p;
    public View q;
    public DmtTextView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public C946270acg f12784t;
    public View u;
    public SmartImageView v;
    public LiveStickerCountView w;
    public LiveStickerCountView x;
    public SmartImageView y;
    public TextView z;

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final Aweme getAweme() {
        return this.e;
    }

    public final InteractStickerStruct getData() {
        return this.a;
    }

    public final InteractSceneType getInteractSceneType() {
        return this.b;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.d;
    }

    public final LiveNoticeStruct getLiveNoticeStruct() {
        return this.c;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0519 A[PHI: r9
      0x0519: PHI (r9v3 android.view.View) = (r9v4 android.view.View), (r9v5 android.view.View) binds: [B:272:0x0517, B:538:0x0a42] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:550:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0acg] */
    @Override // X.InterfaceC1665500tKj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W9(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r26, com.ss.android.ugc.aweme.sticker.InteractStickerParams r27, com.ss.android.ugc.aweme.base.InteractSceneType r28, com.ss.android.ugc.aweme.feed.model.Aweme r29, X.InterfaceC1666970tN6 r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView.W9(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct, com.ss.android.ugc.aweme.sticker.InteractStickerParams, com.ss.android.ugc.aweme.base.InteractSceneType, com.ss.android.ugc.aweme.feed.model.Aweme, X.0tN6):void");
    }

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
        Disposable disposable = this.H;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
        Disposable disposable = this.H;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final CompositeDisposable getDisposables() {
        return (CompositeDisposable) this.g.getValue();
    }

    public final boolean X1() {
        InterfaceC946280ach extra;
        LiveNoticeStruct liveNoticeStruct = this.c;
        if (liveNoticeStruct == null || (extra = liveNoticeStruct.getExtra()) == null || !extra.isAvatarStyle()) {
            return false;
        }
        return true;
    }

    public final boolean Z1() {
        InterfaceC946280ach extra;
        LiveNoticeStruct liveNoticeStruct = this.c;
        if (liveNoticeStruct == null || (extra = liveNoticeStruct.getExtra()) == null || extra.isPremiere() != 1) {
            return false;
        }
        return true;
    }

    public final boolean a2() {
        InterfaceC946280ach extra;
        LiveNoticeStruct liveNoticeStruct = this.c;
        if (liveNoticeStruct == null || (extra = liveNoticeStruct.getExtra()) == null || !extra.isVS()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
        Disposable disposable = this.H;
        if (disposable != null) {
            disposable.dispose();
        }
        getDisposables().dispose();
        if (this.b != InteractSceneType.VIEW) {
            EventCenter.unregisterJsEventSubscriber("sticker_live_appointment", this.f12782J);
        }
    }

    private final String getBookingAnchorId() {
        String str;
        String stickerOwnerUid;
        InterfaceC946280ach extra;
        C1665280tKN c1665280tKN;
        InteractStickerParams interactStickerParams = this.d;
        if (interactStickerParams == null || (c1665280tKN = interactStickerParams.LJIJI) == null || (str = c1665280tKN.LIZIZ) == null) {
            str = "";
        }
        LiveNoticeStruct liveNoticeStruct = this.c;
        if (liveNoticeStruct != null && (extra = liveNoticeStruct.getExtra()) != null) {
            stickerOwnerUid = extra.getStickerOwnerUid();
        } else {
            stickerOwnerUid = null;
        }
        if (!TextUtils.isEmpty(stickerOwnerUid) && !TextUtils.equals(stickerOwnerUid, str)) {
            if (stickerOwnerUid == null) {
                return "";
            }
            return stickerOwnerUid;
        }
        return str;
    }

    private final View getProductClickView() {
        if (LiveStickerClickAreaExperiment.LIZ()) {
            View view = this.F;
            if (view != null) {
                view.setVisibility(8);
            }
            Group group = this.D;
            if (group != null) {
                group.setVisibility(0);
            }
            return this.B;
        }
        Group group2 = this.D;
        if (group2 != null) {
            group2.setVisibility(8);
        }
        return this.q;
    }

    private final View getProductSubscribeView() {
        if (LiveStickerClickAreaExperiment.LIZ()) {
            View view = this.F;
            if (view != null) {
                view.setVisibility(8);
            }
            Group group = this.D;
            if (group != null) {
                group.setVisibility(0);
            }
            return this.C;
        }
        Group group2 = this.D;
        if (group2 != null) {
            group2.setVisibility(8);
        }
        View view2 = this.F;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        return this.F;
    }

    private final String getPushOpenType() {
        boolean zLJFF = LiveOuterService.LLLLLLIL().LJFF();
        if (C0HDD.LIZJ(getContext())) {
            if (zLJFF) {
                return "inner_and_outer";
            }
            return "outer";
        }
        if (zLJFF) {
            return "inner";
        }
        return "none";
    }

    public final boolean g2() {
        long stageId;
        InterfaceC946280ach extra;
        InterfaceC946280ach extra2;
        LiveNoticeStruct liveNoticeStruct = this.c;
        if (liveNoticeStruct != null && (extra2 = liveNoticeStruct.getExtra()) != null) {
            stageId = extra2.getStageId();
        } else {
            stageId = -1;
        }
        LiveNoticeStruct liveNoticeStruct2 = this.c;
        if (((liveNoticeStruct2 != null && (extra = liveNoticeStruct2.getExtra()) != null && extra.hasAppointmentTicket()) || stageId > 0) && LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            return true;
        }
        return false;
    }

    public final String getSubscribeSucToast() throws Resources.NotFoundException {
        boolean z = C00ER.LIZ;
        if (C00ER.LIZ) {
            if (Z1()) {
                String string = getResources().getString(R.string.__res_0x7f111f50);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = getResources().getString(R.string.__res_0x7f111f4e);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = getResources().getString(R.string.__res_0x7f111f4d);
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    public final void z2() throws Resources.NotFoundException {
        if (this.f && !X1()) {
            Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f084391);
            ConstraintLayout constraintLayout = this.p;
            if (constraintLayout != null) {
                constraintLayout.setBackground(drawable);
                return;
            }
            return;
        }
        D2();
    }

    private final String getLiveOrPremiereTitle() throws Resources.NotFoundException {
        String stickerTitle;
        InterfaceC946280ach extra;
        InterfaceC946280ach extra2;
        LiveNoticeStruct liveNoticeStruct = this.c;
        String stickerTitle2 = null;
        if (liveNoticeStruct != null && (extra2 = liveNoticeStruct.getExtra()) != null) {
            stickerTitle = extra2.getStickerTitle();
        } else {
            stickerTitle = null;
        }
        if (!TextUtils.isEmpty(stickerTitle)) {
            LiveNoticeStruct liveNoticeStruct2 = this.c;
            if (liveNoticeStruct2 != null && (extra = liveNoticeStruct2.getExtra()) != null) {
                stickerTitle2 = extra.getStickerTitle();
            }
            Intrinsics.checkNotNull(stickerTitle2);
            return stickerTitle2;
        }
        if (Z1()) {
            String string = getResources().getString(R.string.__res_0x7f111f75);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getResources().getString(R.string.__res_0x7f111f74);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final void D2() {
        List<String> experimentBackground;
        InterfaceC946280ach extra;
        InterfaceC946280ach extra2;
        if (a2()) {
            LiveNoticeStruct liveNoticeStruct = this.c;
            List<String> experimentBackground2 = null;
            if (liveNoticeStruct != null && (extra2 = liveNoticeStruct.getExtra()) != null) {
                experimentBackground = extra2.getExperimentBackground();
            } else {
                experimentBackground = null;
            }
            if (!CollectionUtils.isEmpty(experimentBackground)) {
                LiveNoticeStruct liveNoticeStruct2 = this.c;
                if (liveNoticeStruct2 != null && (extra = liveNoticeStruct2.getExtra()) != null) {
                    experimentBackground2 = extra.getExperimentBackground();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(experimentBackground2));
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0aci
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        LiveInteractStickerView liveInteractStickerView = this.a;
                        ConstraintLayout constraintLayout = liveInteractStickerView.p;
                        if (constraintLayout != null) {
                            constraintLayout.setBackground(liveInteractStickerView.getLiveOrPremiereBackgroundV1());
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null && !bitmap.isRecycled()) {
                            ConstraintLayout constraintLayout = this.a.p;
                            if (constraintLayout != null) {
                                constraintLayout.setBackground(new BitmapDrawable(bitmap));
                                return;
                            }
                            return;
                        }
                        LiveInteractStickerView liveInteractStickerView = this.a;
                        ConstraintLayout constraintLayout2 = liveInteractStickerView.p;
                        if (constraintLayout2 == null) {
                            return;
                        }
                        constraintLayout2.setBackground(liveInteractStickerView.getLiveOrPremiereBackgroundV1());
                    }
                });
                return;
            }
        }
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setBackground(getLiveOrPremiereBackgroundV1());
    }

    public final void L1() throws Resources.NotFoundException {
        CharSequence text;
        Long lValueOf;
        LottieAnimationView lottieAnimationView = this.k;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.f12783m;
        Long lValueOf2 = null;
        if (dmtTextView != null) {
            LiveNoticeStruct liveNoticeStruct = this.c;
            if (liveNoticeStruct != null) {
                lValueOf = Long.valueOf(liveNoticeStruct.getLiveStartTimeInMill());
            } else {
                lValueOf = null;
            }
            dmtTextView.setText(C0M4T.LIZLLL(lValueOf));
        }
        DmtTextView dmtTextView2 = this.l;
        if (dmtTextView2 != null) {
            LiveNoticeStruct liveNoticeStruct2 = this.c;
            if (liveNoticeStruct2 != null) {
                lValueOf2 = Long.valueOf(liveNoticeStruct2.getLiveStartTimeInMill());
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dmtTextView2.setText(C0M4T.LJFF(lValueOf2, context, System.currentTimeMillis()));
        }
        DmtTextView dmtTextView3 = this.o;
        if (dmtTextView3 != null) {
            if (Z1()) {
                text = getResources().getText(R.string.__res_0x7f111f5a);
            } else {
                text = getResources().getText(R.string.__res_0x7f111f59);
            }
            dmtTextView3.setText(text);
        }
        Group group = this.E;
        if (group != null) {
            group.setVisibility(0);
        }
    }

    public final Drawable getLiveOrPremiereBackgroundV1() throws Resources.NotFoundException {
        Drawable drawable;
        Drawable drawable2;
        if (Z1()) {
            if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                drawable2 = getResources().getDrawable(R.drawable.__res_0x7f080d96);
            } else {
                drawable2 = getResources().getDrawable(R.drawable.__res_0x7f084394);
            }
            Intrinsics.checkNotNull(drawable2);
            return drawable2;
        }
        if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
            drawable = getResources().getDrawable(R.drawable.__res_0x7f080526);
        } else {
            drawable = getResources().getDrawable(R.drawable.__res_0x7f084392);
        }
        Intrinsics.checkNotNull(drawable);
        return drawable;
    }

    public final void D1() {
        Long total;
        Long total2;
        LinkedList<AppointmentUserItem> users;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindCountImageViews  ");
        AppointmentSubscribeList appointmentSubscribeList = this.h;
        if (appointmentSubscribeList != null) {
            total = appointmentSubscribeList.getTotal();
        } else {
            total = null;
        }
        sb.append(total);
        StringBuilderCache.release(sb);
        AppointmentSubscribeList appointmentSubscribeList2 = this.h;
        if (appointmentSubscribeList2 == null) {
            return;
        }
        Long total3 = appointmentSubscribeList2.getTotal();
        long jLongValue = 0;
        if (total3 != null && total3.longValue() > 9999) {
            jLongValue = 9999;
        } else {
            AppointmentSubscribeList appointmentSubscribeList3 = this.h;
            if (appointmentSubscribeList3 != null && (total2 = appointmentSubscribeList3.getTotal()) != null) {
                jLongValue = total2.longValue();
            }
        }
        AppointmentSubscribeList appointmentSubscribeList4 = this.h;
        if (appointmentSubscribeList4 != null) {
            users = appointmentSubscribeList4.getUsers();
        } else {
            users = null;
        }
        if (jLongValue > 3) {
            TextView textView = this.z;
            if (textView != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('+');
                sb2.append(jLongValue - 3);
                textView.setText(StringBuilderCache.release(sb2));
            }
        } else {
            TextView textView2 = this.z;
            if (textView2 != null) {
                textView2.setText("");
            }
        }
        d2(users, 0, this.v, false);
        if (users != null) {
            if (users.size() == 1) {
                d2(null, 0, this.w, true);
                LiveStickerCountView liveStickerCountView = this.x;
                if (liveStickerCountView != null) {
                    liveStickerCountView.setVisibility(8);
                    return;
                }
                return;
            }
            if (users == null) {
                return;
            }
            if (users.size() == 2) {
                d2(users, 1, this.w, false);
                d2(null, 0, this.x, true);
            } else {
                if (users.size() < 3) {
                    return;
                }
                d2(users, 1, this.w, false);
                d2(users, 2, this.x, false);
            }
        }
    }

    public final String E1() {
        String string;
        String str;
        String str2;
        InterfaceC946280ach extra;
        HashMap<String, String> logParams;
        C1665280tKN c1665280tKN;
        String str3;
        C1665280tKN c1665280tKN2;
        InterfaceC946280ach extra2;
        HashMap map = new HashMap();
        map.put("push_guide_share_scene", "after_live_reservation");
        map.put("jump_title", "我也去预约");
        map.put("activity_video_type", 151);
        LiveNoticeStruct liveNoticeStruct = this.c;
        String str4 = "";
        if (liveNoticeStruct == null || (extra2 = liveNoticeStruct.getExtra()) == null || (string = Long.valueOf(extra2.getStageId()).toString()) == null) {
            string = "";
        }
        map.put("round_id", string);
        map.put("booking_anchor_id", getBookingAnchorId());
        InteractStickerParams interactStickerParams = this.d;
        if (interactStickerParams == null || (c1665280tKN2 = interactStickerParams.LJIJI) == null || (str = c1665280tKN2.LIZ) == null) {
            str = "";
        }
        map.put("enter_from_merge", str);
        map.put("enter_method", "video_sticker");
        InteractStickerParams interactStickerParams2 = this.d;
        if (interactStickerParams2 != null && (c1665280tKN = interactStickerParams2.LJIJI) != null && (str3 = c1665280tKN.LIZIZ) != null) {
            str4 = str3;
        }
        map.put("anchor_id", str4);
        if (Intrinsics.areEqual(this.I, C946260acf.LIZ)) {
            str2 = "not_booking";
        } else {
            str2 = "booking";
        }
        map.put("booking_status", str2);
        LiveNoticeStruct liveNoticeStruct2 = this.c;
        if (liveNoticeStruct2 != null && (extra = liveNoticeStruct2.getExtra()) != null && (logParams = extra.getLogParams()) != null) {
            for (Map.Entry<String, String> entry : logParams.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        String json = GsonUtil.toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void I1() throws Resources.NotFoundException {
        TextPaint paint;
        CharSequence text;
        Long lValueOf;
        Long lValueOf2;
        LottieAnimationView lottieAnimationView = this.k;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.r;
        if (dmtTextView != null) {
            dmtTextView.setText(R.string.__res_0x7f111f61);
        }
        DmtTextView dmtTextView2 = this.f12783m;
        if (dmtTextView2 != null) {
            LiveNoticeStruct liveNoticeStruct = this.c;
            if (liveNoticeStruct != null) {
                lValueOf2 = Long.valueOf(liveNoticeStruct.getLiveStartTimeInMill());
            } else {
                lValueOf2 = null;
            }
            dmtTextView2.setText(C0M4T.LIZLLL(lValueOf2));
        }
        DmtTextView dmtTextView3 = this.l;
        if (dmtTextView3 != null) {
            LiveNoticeStruct liveNoticeStruct2 = this.c;
            if (liveNoticeStruct2 != null) {
                lValueOf = Long.valueOf(liveNoticeStruct2.getLiveStartTimeInMill());
            } else {
                lValueOf = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dmtTextView3.setText(C0M4T.LIZJ(lValueOf, context));
        }
        DmtTextView dmtTextView4 = this.o;
        if (dmtTextView4 != null) {
            if (Z1()) {
                text = getResources().getText(R.string.__res_0x7f111f5a);
            } else {
                text = getResources().getText(R.string.__res_0x7f111f59);
            }
            dmtTextView4.setText(text);
        }
        if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
            DmtTextView dmtTextView5 = this.o;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061231));
            }
        } else {
            DmtTextView dmtTextView6 = this.o;
            if (dmtTextView6 != null) {
                dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061232));
            }
        }
        DmtTextView dmtTextView7 = this.o;
        if (dmtTextView7 != null && (paint = dmtTextView7.getPaint()) != null) {
            paint.setShader(null);
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            linearLayout.setTranslationX(0.0f);
        }
    }

    public final void T1() {
        long liveStartTime;
        long j;
        long j2;
        Observable<LiveShareTicketResponse> observableJust;
        long stageId;
        InterfaceC946280ach extra;
        String aid;
        User author;
        String uid;
        AbstractC946250ace abstractC946250ace = this.I;
        C946240acd c946240acd = C946240acd.LIZ;
        if (Intrinsics.areEqual(abstractC946250ace, c946240acd)) {
            f2("trailer_like_cancel");
            h2("live_appointment_cancel");
        } else {
            f2("trailer_like_click");
            h2("live_appointment_click");
        }
        e2(null, "livesdk_live_announce_card_click");
        LiveNotice liveNotice = this.G;
        LiveNoticeStruct liveNoticeStruct = this.c;
        long appointmentId = 0;
        if (liveNoticeStruct != null) {
            liveStartTime = liveNoticeStruct.getLiveStartTime();
        } else {
            liveStartTime = 0;
        }
        Aweme aweme = this.e;
        if (aweme != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.I, c946240acd);
        Aweme aweme2 = this.e;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            j2 = Long.parseLong(aid);
        } else {
            j2 = 0;
        }
        Observable<LiveNoticeSubscribeResponse> observableSubscribe = liveNotice.subscribe(11, liveStartTime, j, zAreEqual ? 1 : 0, j2);
        if (Intrinsics.areEqual(this.I, C946260acf.LIZ) && g2()) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            LiveNoticeStruct liveNoticeStruct2 = this.c;
            if (liveNoticeStruct2 != null && (extra = liveNoticeStruct2.getExtra()) != null) {
                stageId = extra.getStageId();
            } else {
                stageId = 0;
            }
            LiveNoticeStruct liveNoticeStruct3 = this.c;
            if (liveNoticeStruct3 != null) {
                appointmentId = liveNoticeStruct3.getAppointmentId();
            }
            observableJust = iLiveOuterServiceLLLLLLIL.LLJJIII(stageId, appointmentId);
        } else {
            observableJust = Observable.just(new LiveShareTicketResponse());
        }
        Disposable disposable = this.H;
        if (disposable != null) {
            disposable.dispose();
        }
        final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(100);
        Observable.zip(observableSubscribe, observableJust, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.0ack
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                this.LIZ = aFLambdaS435S0000000_22;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Pair<? extends LiveNoticeSubscribeResponse, ? extends LiveShareTicketResponse>>() { // from class: X.0acb
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.H = d;
            }

            /* JADX WARN: Removed duplicated region for block: B:71:0x0194  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x019d  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(kotlin.Pair<? extends com.ss.android.ugc.aweme.others.LiveNoticeSubscribeResponse, ? extends com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse> r20) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 513
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C946220acb.onNext(java.lang.Object):void");
            }
        });
    }

    public final void v2() {
        String str;
        String str2;
        TextPaint paint;
        CharSequence text;
        DmtTextView dmtTextView;
        TextPaint paint2;
        if (!Z1() && LiveStickerUIExperiment.LIZ()) {
            DmtTextView dmtTextView2 = this.o;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                return;
            }
            return;
        }
        if (Z1()) {
            DmtTextView dmtTextView3 = this.o;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1797FF"));
            }
            str2 = "#1480FF";
            str = "#1ABBFF";
        } else if (LiveStickerUIExperiment.LIZIZ()) {
            DmtTextView dmtTextView4 = this.o;
            if (dmtTextView4 != null) {
                dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061230));
            }
            str2 = "#FF4D82";
            str = "#FF4D82";
        } else {
            DmtTextView dmtTextView5 = this.o;
            str = "#ED3495";
            if (dmtTextView5 != null) {
                dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"));
            }
            str2 = "#FF1764";
        }
        Rect rect = new Rect();
        DmtTextView dmtTextView6 = this.o;
        if (dmtTextView6 != null && (text = dmtTextView6.getText()) != null && Build.VERSION.SDK_INT >= 29 && (dmtTextView = this.o) != null && (paint2 = dmtTextView.getPaint()) != null) {
            paint2.getTextBounds(text, 0, text.length(), rect);
        }
        DmtTextView dmtTextView7 = this.o;
        if (dmtTextView7 != null && (paint = dmtTextView7.getPaint()) != null) {
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0 * rect.width(), rect.height(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), Shader.TileMode.CLAMP));
        }
    }

    public final void P1() {
        CharSequence text;
        Long lValueOf;
        Long lValueOf2;
        CharSequence text2;
        Long lValueOf3;
        ViewGroup.LayoutParams layoutParams = null;
        Long lValueOf4 = null;
        if (this.f && !X1()) {
            if (Z1()) {
                LottieAnimationView lottieAnimationView = this.k;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setImageResource(R.drawable.__res_0x7f08339a);
                }
            } else {
                LottieAnimationView lottieAnimationView2 = this.k;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setImageResource(R.drawable.__res_0x7f084393);
                }
            }
            LottieAnimationView lottieAnimationView3 = this.k;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setPadding(0, 0, 0, 0);
            }
            DmtTextView dmtTextView = this.f12783m;
            if (dmtTextView != null) {
                LiveNoticeStruct liveNoticeStruct = this.c;
                if (liveNoticeStruct != null) {
                    lValueOf3 = Long.valueOf(liveNoticeStruct.getLiveStartTimeInMill());
                } else {
                    lValueOf3 = null;
                }
                dmtTextView.setText(C0M4T.LIZLLL(lValueOf3));
            }
            DmtTextView dmtTextView2 = this.l;
            if (dmtTextView2 != null) {
                LiveNoticeStruct liveNoticeStruct2 = this.c;
                if (liveNoticeStruct2 != null) {
                    lValueOf4 = Long.valueOf(liveNoticeStruct2.getLiveStartTimeInMill());
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                dmtTextView2.setText(C0M4T.LJFF(lValueOf4, context, System.currentTimeMillis()));
            }
            DmtTextView dmtTextView3 = this.o;
            if (dmtTextView3 != null) {
                if (Z1()) {
                    text2 = getResources().getText(R.string.__res_0x7f111f68);
                } else {
                    text2 = getResources().getText(R.string.__res_0x7f111f66);
                }
                dmtTextView3.setText(text2);
            }
            Group group = this.E;
            if (group != null) {
                group.setVisibility(0);
            }
            this.I = C946260acf.LIZ;
            return;
        }
        if (Z1()) {
            LottieAnimationView lottieAnimationView4 = this.k;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setImageResource(R.drawable.__res_0x7f08339a);
            }
        } else if (LiveStickerUIExperiment.LIZ()) {
            LottieAnimationView lottieAnimationView5 = this.k;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.setImageResource(R.drawable.__res_0x7f08339e);
            }
        } else if (LiveStickerUIExperiment.LIZIZ()) {
            LottieAnimationView lottieAnimationView6 = this.k;
            if (lottieAnimationView6 != null) {
                lottieAnimationView6.setImageResource(R.drawable.__res_0x7f08339d);
            }
        } else {
            LottieAnimationView lottieAnimationView7 = this.k;
            if (lottieAnimationView7 != null) {
                lottieAnimationView7.setImageResource(R.drawable.__res_0x7f08339b);
            }
        }
        DmtTextView dmtTextView4 = this.f12783m;
        if (dmtTextView4 != null) {
            LiveNoticeStruct liveNoticeStruct3 = this.c;
            if (liveNoticeStruct3 != null) {
                lValueOf2 = Long.valueOf(liveNoticeStruct3.getLiveStartTimeInMill());
            } else {
                lValueOf2 = null;
            }
            dmtTextView4.setText(C0M4T.LIZLLL(lValueOf2));
        }
        DmtTextView dmtTextView5 = this.l;
        if (dmtTextView5 != null) {
            LiveNoticeStruct liveNoticeStruct4 = this.c;
            if (liveNoticeStruct4 != null) {
                lValueOf = Long.valueOf(liveNoticeStruct4.getLiveStartTimeInMill());
            } else {
                lValueOf = null;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dmtTextView5.setText(C0M4T.LIZJ(lValueOf, context2));
        }
        DmtTextView dmtTextView6 = this.o;
        if (dmtTextView6 != null) {
            if (Z1()) {
                text = getResources().getText(R.string.__res_0x7f111f68);
            } else {
                text = getResources().getText(R.string.__res_0x7f111f66);
            }
            dmtTextView6.setText(text);
        }
        v2();
        DmtTextView dmtTextView7 = this.o;
        if (dmtTextView7 != null) {
            dmtTextView7.setVisibility(0);
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            ViewCompat.setAccessibilityDelegate(linearLayout, new AccessibilityDelegateCompat() { // from class: X.0acX
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    CharSequence text3;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                    DmtTextView dmtTextView8 = this.a.o;
                    if (dmtTextView8 != null) {
                        text3 = dmtTextView8.getText();
                    } else {
                        text3 = null;
                    }
                    info.setContentDescription(text3);
                }
            });
        }
        DmtTextView dmtTextView8 = this.r;
        if (dmtTextView8 != null) {
            dmtTextView8.setText(R.string.__res_0x7f111f61);
        }
        LottieAnimationView lottieAnimationView8 = this.k;
        if (lottieAnimationView8 != null) {
            layoutParams = lottieAnimationView8.getLayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = DuxUnitExtensionKt.dp2px(8);
        }
        LottieAnimationView lottieAnimationView9 = this.k;
        if (lottieAnimationView9 != null) {
            lottieAnimationView9.setPadding(0, 0, 0, 0);
        }
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 != null) {
            linearLayout2.setTranslationX(0.0f);
        }
        this.I = C946260acf.LIZ;
    }

    public final void Q1() {
        String authorUid;
        Long lValueOf;
        Long lValueOf2;
        int i;
        TextPaint paint;
        String authorUid2;
        Long lValueOf3;
        ViewGroup.LayoutParams layoutParams = null;
        Long lValueOf4 = null;
        if (this.f && !X1()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Aweme aweme = this.e;
            if (aweme != null) {
                authorUid2 = aweme.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            if (!TextUtils.equals(curUserId, authorUid2)) {
                if (Z1()) {
                    LottieAnimationView lottieAnimationView = this.k;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setImageResource(R.drawable.__res_0x7f08339a);
                    }
                } else {
                    LottieAnimationView lottieAnimationView2 = this.k;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setImageResource(R.drawable.__res_0x7f084393);
                    }
                }
                LottieAnimationView lottieAnimationView3 = this.k;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setPadding(0, 0, 0, 0);
                }
                DmtTextView dmtTextView = this.f12783m;
                if (dmtTextView != null) {
                    LiveNoticeStruct liveNoticeStruct = this.c;
                    if (liveNoticeStruct != null) {
                        lValueOf3 = Long.valueOf(liveNoticeStruct.getLiveStartTimeInMill());
                    } else {
                        lValueOf3 = null;
                    }
                    dmtTextView.setText(C0M4T.LIZLLL(lValueOf3));
                }
                DmtTextView dmtTextView2 = this.l;
                if (dmtTextView2 != null) {
                    LiveNoticeStruct liveNoticeStruct2 = this.c;
                    if (liveNoticeStruct2 != null) {
                        lValueOf4 = Long.valueOf(liveNoticeStruct2.getLiveStartTimeInMill());
                    }
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    dmtTextView2.setText(C0M4T.LJFF(lValueOf4, context, System.currentTimeMillis()));
                }
                DmtTextView dmtTextView3 = this.o;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(getResources().getText(R.string.__res_0x7f111f55));
                }
                DmtTextView dmtTextView4 = this.o;
                if (dmtTextView4 != null) {
                    dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061233));
                }
                Group group = this.E;
                if (group != null) {
                    group.setVisibility(0);
                }
                this.I = C946240acd.LIZ;
                return;
            }
            return;
        }
        String curUserId2 = AccountProxyService.userService().getCurUserId();
        Aweme aweme2 = this.e;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (TextUtils.equals(curUserId2, authorUid)) {
            return;
        }
        LottieAnimationView lottieAnimationView4 = this.k;
        if (lottieAnimationView4 != null) {
            if (Z1()) {
                i = R.drawable.__res_0x7f0833a0;
            } else if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                i = R.drawable.__res_0x7f0833a1;
            } else {
                DmtTextView dmtTextView5 = this.o;
                if (dmtTextView5 != null) {
                    dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                }
                DmtTextView dmtTextView6 = this.o;
                if (dmtTextView6 != null && (paint = dmtTextView6.getPaint()) != null) {
                    paint.setShader(null);
                }
                i = R.drawable.__res_0x7f0828f0;
            }
            lottieAnimationView4.setImageResource(i);
        }
        DmtTextView dmtTextView7 = this.f12783m;
        if (dmtTextView7 != null) {
            LiveNoticeStruct liveNoticeStruct3 = this.c;
            if (liveNoticeStruct3 != null) {
                lValueOf2 = Long.valueOf(liveNoticeStruct3.getLiveStartTimeInMill());
            } else {
                lValueOf2 = null;
            }
            dmtTextView7.setText(C0M4T.LIZLLL(lValueOf2));
        }
        DmtTextView dmtTextView8 = this.l;
        if (dmtTextView8 != null) {
            LiveNoticeStruct liveNoticeStruct4 = this.c;
            if (liveNoticeStruct4 != null) {
                lValueOf = Long.valueOf(liveNoticeStruct4.getLiveStartTimeInMill());
            } else {
                lValueOf = null;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dmtTextView8.setText(C0M4T.LIZJ(lValueOf, context2));
        }
        DmtTextView dmtTextView9 = this.o;
        if (dmtTextView9 != null) {
            dmtTextView9.setText(getResources().getText(R.string.__res_0x7f111f55));
        }
        DmtTextView dmtTextView10 = this.o;
        if (dmtTextView10 != null) {
            dmtTextView10.setVisibility(0);
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            ViewCompat.setAccessibilityDelegate(linearLayout, new AccessibilityDelegateCompat() { // from class: X.0acW
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                    info.setContentDescription(this.a.getResources().getString(R.string.__res_0x7f111f65));
                }
            });
        }
        DmtTextView dmtTextView11 = this.r;
        if (dmtTextView11 != null) {
            dmtTextView11.setText(R.string.__res_0x7f111f61);
        }
        LottieAnimationView lottieAnimationView5 = this.k;
        if (lottieAnimationView5 != null) {
            layoutParams = lottieAnimationView5.getLayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = DuxUnitExtensionKt.dp2px(6);
        }
        LottieAnimationView lottieAnimationView6 = this.k;
        if (lottieAnimationView6 != null) {
            lottieAnimationView6.setPadding(0, 0, 0, 0);
        }
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 != null) {
            TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0acj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout linearLayout3 = this.a.n;
                    if (linearLayout3 != null) {
                        linearLayout3.setTranslationX(0.0f);
                    }
                }
            });
        }
        this.I = C946240acd.LIZ;
    }

    public final void setAweme(Aweme aweme) {
        this.e = aweme;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.a = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.d = interactStickerParams;
    }

    public final void setLiveNoticeStruct(LiveNoticeStruct liveNoticeStruct) {
        this.c = liveNoticeStruct;
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setInteractSceneType(InteractSceneType interactSceneType) {
        Intrinsics.checkNotNullParameter(interactSceneType, "<set-?>");
        this.b = interactSceneType;
    }

    public final void q2(String str) {
        LottieAnimationView lottieAnimationView = this.k;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(str);
        }
        LottieAnimationView lottieAnimationView2 = this.k;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView3 = this.k;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
        LottieAnimationView lottieAnimationView4 = this.k;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setRepeatCount(-1);
        }
    }

    private final void setStickerProductStyle(LiveNoticeStruct liveNoticeStruct) throws Resources.NotFoundException {
        if (V1(liveNoticeStruct)) {
            z2();
            View view = this.q;
            if (view != null) {
                view.setVisibility(0);
            }
            View productClickView = getProductClickView();
            if (productClickView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productClickView, new ACListenerS35S0200000_22(this, liveNoticeStruct, 39));
                return;
            }
            return;
        }
        z2();
        View view2 = this.q;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final boolean V1(LiveNoticeStruct liveNoticeStruct) {
        String str;
        List<Long> promotionIds;
        if (liveNoticeStruct != null) {
            str = liveNoticeStruct.promotionDetail;
        } else {
            str = null;
        }
        if ((StringUtilsKt.isNonNullOrEmpty(str) && (liveNoticeStruct == null || liveNoticeStruct.getStatus() != 2)) || (this.b == InteractSceneType.VIEW && liveNoticeStruct != null && (promotionIds = liveNoticeStruct.getPromotionIds()) != null && promotionIds.size() >= 3)) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.l.liv309", "com_ss_android_ugc_aweme_sticker_live_LiveInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
        String authorUid;
        long appointmentId;
        LiveNoticeStruct liveNoticeStruct;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected(");
        sb.append(z);
        sb.append(')');
        CrashlyticsWrapper.log("LiveInteractStickerView", StringBuilderCache.release(sb));
        if (z && this.b != InteractSceneType.VIEW) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Aweme aweme = this.e;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (!TextUtils.equals(curUserId, authorUid)) {
                C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
                InteractStickerStruct interactStickerStruct = this.a;
                if (interactStickerStruct != null && (liveNoticeStruct = interactStickerStruct.getLiveNoticeStruct()) != null) {
                    appointmentId = liveNoticeStruct.getAppointmentId();
                } else {
                    appointmentId = 0;
                }
                ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(this, 668);
                AFLambdaS320S0000000_22 onFailed = AFLambdaS320S0000000_22.get$arr$(986);
                c20841816aLLLD.getClass();
                Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                Disposable disposableLIZ = LiveAppointmentStatusHelper.LIZ(appointmentId, aLambdaS906S0100000_22, onFailed);
                if (disposableLIZ != null) {
                    getDisposables().add(disposableLIZ);
                }
            }
        }
    }

    public final void f2(String str) {
        String str2;
        String str3;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InteractStickerParams interactStickerParams = this.d;
        String aid = null;
        if (interactStickerParams != null && (c1665280tKN2 = interactStickerParams.LJIJI) != null) {
            str2 = c1665280tKN2.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        InteractStickerParams interactStickerParams2 = this.d;
        if (interactStickerParams2 != null && (c1665280tKN = interactStickerParams2.LJIJI) != null) {
            str3 = c1665280tKN.LIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        Aweme aweme = this.e;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        eventMapBuilderNewBuilder.appendParam("to_user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("is_with_product", V1(this.c) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView", "com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView", "mobLiveNoticeShowAndClick", "(Ljava/lang/String;)V", "0");
    }

    public final void h2(String str) throws JSONException {
        String str2;
        String string;
        String string2;
        String str3;
        String string3;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.e);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 15 && awemeRawAdLIZIZ.getExternalAction() == 249) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Aweme aweme = this.e;
            HashMap map = new HashMap();
            InteractStickerParams interactStickerParams = this.d;
            String str4 = "";
            if (interactStickerParams == null || (c1665280tKN2 = interactStickerParams.LJIJI) == null || (str2 = c1665280tKN2.LIZIZ) == null) {
                str2 = "";
            }
            map.put("anchor_id", str2);
            LiveNoticeStruct liveNoticeStruct = this.c;
            if (liveNoticeStruct == null || (string = Long.valueOf(liveNoticeStruct.getRoomId()).toString()) == null) {
                string = "";
            }
            map.put("room_id", string);
            LiveNoticeStruct liveNoticeStruct2 = this.c;
            if (liveNoticeStruct2 == null || (string2 = Long.valueOf(liveNoticeStruct2.getAppointmentId()).toString()) == null) {
                string2 = "";
            }
            map.put("appointment_id", string2);
            iFeedRawAdLogServiceLJLLI.onAdEvent(aweme, "draw_ad", str, null, map);
            if (Intrinsics.areEqual(str, "live_appointment_click")) {
                IFeedRawAdLogService iFeedRawAdLogServiceLJLLI2 = FeedRawAdLogServiceImpl.LJLLI();
                Context context = getContext();
                Aweme aweme2 = this.e;
                HashMap map2 = new HashMap();
                JSONObject jSONObject = new JSONObject();
                InteractStickerParams interactStickerParams2 = this.d;
                if (interactStickerParams2 == null || (c1665280tKN = interactStickerParams2.LJIJI) == null || (str3 = c1665280tKN.LIZIZ) == null) {
                    str3 = "";
                }
                jSONObject.putOpt("anchor_id", str3);
                LiveNoticeStruct liveNoticeStruct3 = this.c;
                if (liveNoticeStruct3 != null && (string3 = Long.valueOf(liveNoticeStruct3.getRoomId()).toString()) != null) {
                    str4 = string3;
                }
                jSONObject.putOpt("room_id", str4);
                map2.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                iFeedRawAdLogServiceLJLLI2.LJJLIIIJLJLI(context, aweme2, null, map2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00fc, code lost:
    
        if (r4.size() != 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00fe, code lost:
    
        r0 = new com.ss.android.ugc.aweme.feed.model.live.AppointmentUserItem();
        r0.LIZIZ(r8);
        r4.addFirst(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H1(boolean r13) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView.H1(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0acc] */
    public LiveInteractStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = InteractSceneType.VIEW;
        this.f = LiveStickerUIExperiment.LIZJ();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(985));
        LiveNotice.LIZ.getClass();
        this.G = C0G08.LIZ();
        this.I = C946260acf.LIZ;
        this.f12782J = new JsEventSubscriber() { // from class: X.0acc
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                XReadableMap params;
                LiveNoticeStruct liveNoticeStruct;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params2 = jsEvent.getParams();
                Long lValueOf = null;
                if (params2 != null) {
                    string = params2.getString("appointmentId");
                } else {
                    string = null;
                }
                LiveNoticeStruct liveNoticeStruct2 = this.a.getLiveNoticeStruct();
                if (liveNoticeStruct2 != null) {
                    lValueOf = Long.valueOf(liveNoticeStruct2.getAppointmentId());
                }
                if (Intrinsics.areEqual(string, String.valueOf(lValueOf)) && (params = jsEvent.getParams()) != null) {
                    boolean z = params.getBoolean("isApply");
                    LiveInteractStickerView liveInteractStickerView = this.a;
                    LiveNoticeStruct liveNoticeStruct3 = liveInteractStickerView.getLiveNoticeStruct();
                    if ((liveNoticeStruct3 != null && liveNoticeStruct3.getStatus() == 0) || ((liveNoticeStruct = liveInteractStickerView.getLiveNoticeStruct()) != null && liveNoticeStruct.getStatus() == 1)) {
                        if (z) {
                            liveInteractStickerView.Q1();
                        } else {
                            liveInteractStickerView.P1();
                        }
                    }
                }
            }
        };
    }

    public final void e2(Boolean bool, String str) throws JSONException {
        String str2;
        String curUserId;
        String str3;
        String str4;
        long jLongValue;
        String str5;
        InterfaceC946280ach extra;
        HashMap<String, String> logParams;
        Long total;
        String aid;
        C1665280tKN c1665280tKN;
        LiveNoticeStruct liveNoticeStruct;
        C1665280tKN c1665280tKN2;
        InteractStickerParams interactStickerParams = this.d;
        String str6 = "";
        if (interactStickerParams == null || (c1665280tKN2 = interactStickerParams.LJIJI) == null || (str2 = c1665280tKN2.LIZIZ) == null) {
            str2 = "";
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        String string = null;
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        String str7 = "0";
        if (!TextUtils.equals(curUserId, str2)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        if (Intrinsics.areEqual(this.I, C946260acf.LIZ) && ((liveNoticeStruct = this.c) == null || liveNoticeStruct.getStatus() < 2)) {
            str7 = ProfileManager.VERSION;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        InteractStickerParams interactStickerParams2 = this.d;
        if (interactStickerParams2 != null && (c1665280tKN = interactStickerParams2.LJIJI) != null) {
            str4 = c1665280tKN.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str4);
        Aweme aweme = this.e;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str6 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str6);
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_sticker");
        eventMapBuilderNewBuilder.appendParam("announce_type", "single");
        LiveNoticeStruct liveNoticeStruct2 = this.c;
        if (liveNoticeStruct2 != null) {
            string = Long.valueOf(liveNoticeStruct2.getAppointmentId()).toString();
        }
        eventMapBuilderNewBuilder.appendParam("appointment_id", string);
        eventMapBuilderNewBuilder.appendParam("push_open_type", getPushOpenType());
        eventMapBuilderNewBuilder.appendParam("is_anchor", str3);
        eventMapBuilderNewBuilder.appendParam("is_able_click", str7);
        AppointmentSubscribeList appointmentSubscribeList = this.h;
        if (appointmentSubscribeList != null && (total = appointmentSubscribeList.getTotal()) != null) {
            jLongValue = total.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("appoint_cnt", jLongValue);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", Long.parseLong(str2))));
            eventMapBuilderNewBuilder.appendParam("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.l.liv309", "mlivann1care", "java/lang/Exception", ProfileManager.VERSION);
        }
        AbstractC946250ace abstractC946250ace = this.I;
        C946260acf c946260acf = C946260acf.LIZ;
        String str8 = "booking";
        if (Intrinsics.areEqual(abstractC946250ace, c946260acf)) {
            str5 = "booking";
        } else {
            str5 = "cancel";
        }
        eventMapBuilderNewBuilder.appendParam("click_type", str5);
        eventMapBuilderNewBuilder.appendParam("booking_anchor_id", getBookingAnchorId());
        if (Intrinsics.areEqual(this.I, c946260acf)) {
            str8 = "not_booking";
        }
        eventMapBuilderNewBuilder.appendParam("booking_status", str8);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            eventMapBuilderNewBuilder.appendParam("is_ticket", ProfileManager.VERSION);
        }
        LiveNoticeStruct liveNoticeStruct3 = this.c;
        if (liveNoticeStruct3 != null && (extra = liveNoticeStruct3.getExtra()) != null && (logParams = extra.getLogParams()) != null) {
            for (Map.Entry<String, String> entry : logParams.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView", "com.ss.android.ugc.aweme.sticker.live.LiveInteractStickerView", "mobLiveAnnounceCardEvent", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    public static void d2(List list, int i, SmartImageView smartImageView, boolean z) {
        List<String> urls;
        IImageModel avatarThumb;
        if (smartImageView == null) {
            return;
        }
        smartImageView.setVisibility(0);
        if (z) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0828d8);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        } else {
            if (list == null || list.size() <= i) {
                return;
            }
            IBaseUser iBaseUserLIZ = ((AppointmentUserItem) list.get(i)).LIZ();
            if (iBaseUserLIZ != null && (avatarThumb = iBaseUserLIZ.getAvatarThumb()) != null) {
                urls = avatarThumb.getUrls();
            } else {
                urls = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(urls));
            lightenImageRequestBuilderLoad2.into(smartImageView);
            lightenImageRequestBuilderLoad2.display();
            if (!(smartImageView instanceof LiveStickerCountView)) {
                return;
            }
            ((LiveStickerCountView) smartImageView).invalidate();
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        C1338990kq6.LIZJ(this, struct, location, containerPosition, container, i, i2);
        if (LiveStickerUIExperiment.LIZJ()) {
            if (getX() < 0.0f) {
                setX(UIUtils.dip2Px(40.0f));
            }
            if (getX() > i - getWidth()) {
                setX((i - getWidth()) - UIUtils.dip2Px(40.0f));
            }
        }
    }
}
