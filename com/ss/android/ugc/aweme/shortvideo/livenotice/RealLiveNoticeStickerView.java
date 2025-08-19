package com.ss.android.ugc.aweme.shortvideo.livenotice;

import X.C0M4T;
import X.C0M4U;
import X.C0XNL;
import X.C2227308hI;
import X.C225800nF;
import X.C946530ad6;
import X.C946540ad7;
import X.InterfaceC946280ach;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.sticker.LiveStickerClickAreaExperiment;
import com.ss.android.ugc.aweme.feed.sticker.LiveStickerUIExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.sticker.live.LiveStickerCountView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class RealLiveNoticeStickerView extends FrameLayout {
    public String A;
    public C946530ad6 B;
    public String C;
    public Disposable D;
    public C946540ad7 E;
    public ConstraintLayout a;
    public ConstraintLayout b;
    public DmtTextView c;
    public DmtTextView d;
    public View e;
    public SmartImageView f;
    public LiveStickerCountView g;
    public DmtTextView h;
    public ImageView i;
    public View j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f12487m;
    public SmartImageView n;
    public long o;
    public long p;
    public final long q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12488t;
    public boolean u;
    public boolean v;
    public long w;
    public final List<Long> x;
    public final List<String> y;
    public String z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RealLiveNoticeStickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Disposable getAnchorForecastAuthDisposable() {
        return this.D;
    }

    public final boolean getCurrentCDEconomyVisibility() {
        return this.f12488t;
    }

    public final long getCurrentSelectTime() {
        return this.p;
    }

    public final C946530ad6 getDraftDialogData() {
        return this.B;
    }

    public final String getDraftEventName() {
        return this.C;
    }

    public final boolean getFirstInEdit() {
        return this.r;
    }

    public final boolean getInitCDEconomyVisibility() {
        return this.s;
    }

    public final long getInitLiveNoticeTime() {
        return this.o;
    }

    public final boolean getStickerCountViewVisibility() {
        return this.u;
    }

    public final boolean getWithAvatar() {
        return this.v;
    }

    public final void LIZIZ() {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060287));
        }
        DmtTextView dmtTextView2 = this.d;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060287));
        }
        DmtTextView dmtTextView3 = this.h;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06123e));
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08339c);
        }
        View view = this.j;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f08063a);
        }
    }

    public final LiveNoticeStruct getCountDownStruct() {
        LiveNoticeStruct liveNoticeStruct = new LiveNoticeStruct();
        LiveNoticeStruct.LiveNoticeStructExtra liveNoticeStructExtra = new LiveNoticeStruct.LiveNoticeStructExtra();
        liveNoticeStructExtra.setShowCountView(C225800nF.LIZ ? 1 : 0);
        liveNoticeStruct.setExtra(liveNoticeStructExtra);
        liveNoticeStruct.setLiveStartTime(this.o / 1000);
        liveNoticeStruct.setStatus(1);
        liveNoticeStruct.setCanSubscribe(true);
        liveNoticeStruct.setHasSubscribe(false);
        liveNoticeStruct.setRoomId(1L);
        if (this.s && (this.w != 0 || (!this.x.isEmpty()))) {
            liveNoticeStruct.setType(1);
            liveNoticeStruct.setAppointmentId(this.w);
            liveNoticeStruct.setPromotionIds(new ArrayList());
            liveNoticeStruct.getPromotionIds().addAll(this.x);
            liveNoticeStruct.draftEventName = this.A;
            liveNoticeStruct.draftSchema = this.z;
            ArrayList arrayList = new ArrayList();
            liveNoticeStruct.draftCoverUrl = arrayList;
            arrayList.addAll(this.y);
            return liveNoticeStruct;
        }
        liveNoticeStruct.setType(0);
        liveNoticeStruct.setAppointmentId(0L);
        liveNoticeStruct.setPromotionIds(new ArrayList());
        liveNoticeStruct.draftEventName = "";
        liveNoticeStruct.draftSchema = "";
        liveNoticeStruct.draftCoverUrl = new ArrayList();
        return liveNoticeStruct;
    }

    public final void setAnchorForecastAuthDisposable(Disposable disposable) {
        this.D = disposable;
    }

    public final void setCurrentCDEconomyVisibility(boolean z) {
        this.f12488t = z;
    }

    public final void setCurrentSelectTime(long j) {
        this.p = j;
    }

    public final void setDraftDialogData(C946530ad6 c946530ad6) {
        this.B = c946530ad6;
    }

    public final void setDraftEventName(String str) {
        this.C = str;
    }

    public final void setFirstInEdit(boolean z) {
        this.r = z;
    }

    public final void setInitCDEconomyVisibility(boolean z) {
        this.s = z;
    }

    public final void setInitLiveNoticeTime(long j) {
        this.o = j;
    }

    public final void setStickerCountViewVisibility(boolean z) {
        this.u = z;
    }

    public final void setWithAvatar(boolean z) {
        this.v = z;
    }

    public final void setInitTime(long j) {
        if (this.o == 0) {
            this.o = j;
        }
        if (this.p == 0) {
            long j2 = this.o;
            this.p = j2;
            setTime(j2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.liv570.RealLiveNoticeStickerView", "com_ss_android_ugc_aweme_shortvideo_livenotice_RealLiveNoticeStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDraftDialogData(LiveNoticeStruct liveNoticeStruct) {
        if (liveNoticeStruct != null) {
            C946530ad6 c946530ad6 = new C946530ad6(null);
            this.B = c946530ad6;
            long appointmentId = liveNoticeStruct.getAppointmentId();
            c946530ad6.LIZJ = appointmentId;
            long liveStartTimeInMill = 0;
            if (appointmentId != 0) {
                liveStartTimeInMill = liveNoticeStruct.getLiveStartTimeInMill();
            }
            c946530ad6.LJFF = liveStartTimeInMill;
            String str = liveNoticeStruct.draftSchema;
            if (str == null) {
                str = "";
            }
            c946530ad6.LIZIZ = str;
            boolean z = true;
            if (liveNoticeStruct.getType() != 1) {
                z = false;
            }
            c946530ad6.LIZ = z;
            if (liveNoticeStruct.getPromotionIds() != null) {
                c946530ad6.LJ.clear();
                List<Long> list = c946530ad6.LJ;
                List<Long> promotionIds = liveNoticeStruct.getPromotionIds();
                Intrinsics.checkNotNullExpressionValue(promotionIds, "getPromotionIds(...)");
                list.addAll(promotionIds);
            }
            if (liveNoticeStruct.draftCoverUrl != null) {
                c946530ad6.LIZLLL.clear();
                List<String> list2 = c946530ad6.LIZLLL;
                List<String> draftCoverUrl = liveNoticeStruct.draftCoverUrl;
                Intrinsics.checkNotNullExpressionValue(draftCoverUrl, "draftCoverUrl");
                list2.addAll(draftCoverUrl);
            }
            this.C = liveNoticeStruct.draftEventName;
        }
    }

    public final void setTime(long j) {
        this.p = j;
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            dmtTextView.setText(C0M4U.LIZIZ(Long.valueOf(j)));
        }
        if (LiveStickerUIExperiment.LIZJ() && !this.v) {
            DmtTextView dmtTextView2 = this.c;
            if (dmtTextView2 != null) {
                Long lValueOf = Long.valueOf(j);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                dmtTextView2.setText(C0M4T.LJFF(lValueOf, context, this.q));
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.c;
        if (dmtTextView3 == null) {
            return;
        }
        Long lValueOf2 = Long.valueOf(j);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        dmtTextView3.setText(C0M4U.LIZ(lValueOf2, context2, this.q));
    }

    public final void LIZ(LiveNoticeStruct liveNoticeStruct) throws Throwable {
        boolean z;
        C946540ad7 c946540ad7;
        List<String> avatar;
        String title;
        if (liveNoticeStruct != null) {
            InterfaceC946280ach extra = liveNoticeStruct.getExtra();
            if (extra != null && extra.isAvatarStyle()) {
                z = true;
            } else {
                z = false;
            }
            List<String> avatar2 = null;
            if (z && this.E == null) {
                ConstraintLayout constraintLayout = this.a;
                if (constraintLayout != null && constraintLayout.getParent() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.a);
                }
                LIZJ(true);
            }
            if (liveNoticeStruct != null) {
                InterfaceC946280ach extra2 = liveNoticeStruct.getExtra();
                if (extra2 != null && extra2.isAvatarStyle() && (c946540ad7 = this.E) != null) {
                    TextView textView = c946540ad7.LIZJ;
                    if (textView != null) {
                        textView.setText(C0M4U.LIZIZ(Long.valueOf(liveNoticeStruct.getLiveStartTimeInMill())));
                    }
                    TextView textView2 = c946540ad7.LIZLLL;
                    if (textView2 != null) {
                        textView2.setText(C0M4U.LIZ(Long.valueOf(liveNoticeStruct.getLiveStartTimeInMill()), c946540ad7.LIZ, System.currentTimeMillis()));
                    }
                    TextView textView3 = c946540ad7.LJ;
                    if (textView3 != null) {
                        InterfaceC946280ach extra3 = liveNoticeStruct.getExtra();
                        if (extra3 != null) {
                            title = extra3.getTitle();
                        } else {
                            title = null;
                        }
                        textView3.setText(title);
                    }
                    InterfaceC946280ach extra4 = liveNoticeStruct.getExtra();
                    if (extra4 != null && (avatar = extra4.getAvatar()) != null && (true ^ avatar.isEmpty())) {
                        UrlModel urlModel = new UrlModel();
                        InterfaceC946280ach extra5 = liveNoticeStruct.getExtra();
                        if (extra5 != null) {
                            avatar2 = extra5.getAvatar();
                        }
                        urlModel.setUrlList(avatar2);
                        SmartCircleImageView smartCircleImageView = c946540ad7.LJFF;
                        if (smartCircleImageView != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                            lightenImageRequestBuilderLoad.into(smartCircleImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                }
                setTime(liveNoticeStruct.getLiveStartTimeInMill());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r5) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.livenotice.RealLiveNoticeStickerView.LIZJ(boolean):void");
    }

    public final void setCDEconomyLiveNotice(boolean z) {
        User curUser;
        UrlModel avatarThumb;
        View view = this.k;
        if (view != null) {
            this.f12488t = z;
            int i = 0;
            int i2 = R.drawable.__res_0x7f082773;
            List<String> urlList = null;
            ViewGroup.LayoutParams layoutParams = null;
            ViewGroup.LayoutParams layoutParams2 = null;
            urlList = null;
            if (z) {
                View view2 = this.e;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                if (this.v) {
                    DmtTextView dmtTextView = this.f12487m;
                    if (dmtTextView != null) {
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06122e));
                    }
                    ImageView imageView = this.l;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f083114);
                    }
                } else if (!LiveStickerUIExperiment.LIZJ()) {
                    if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                        DmtTextView dmtTextView2 = this.f12487m;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06122e));
                        }
                        ImageView imageView2 = this.l;
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.__res_0x7f083114);
                        }
                    } else {
                        DmtTextView dmtTextView3 = this.f12487m;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06122f));
                        }
                        ImageView imageView3 = this.l;
                        if (imageView3 != null) {
                            imageView3.setImageResource(R.drawable.__res_0x7f082773);
                        }
                    }
                } else if (LiveStickerClickAreaExperiment.LIZ()) {
                    DmtTextView dmtTextView4 = this.f12487m;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setTextSize(13.0f);
                    }
                    DmtTextView dmtTextView5 = this.f12487m;
                    if (dmtTextView5 != null) {
                        ViewExtensionFunctionsKt.setBold(dmtTextView5, true, true);
                    }
                    ImageView imageView4 = this.l;
                    if (imageView4 != null) {
                        ViewGroup.LayoutParams layoutParams3 = imageView4.getLayoutParams();
                        if (layoutParams3 != null) {
                            float f = 10;
                            layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams = layoutParams3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, layoutParams);
                    }
                    if (((Number) LiveStickerClickAreaExperiment.LIZ.getValue()).intValue() == 2) {
                        DmtTextView dmtTextView6 = this.f12487m;
                        if (dmtTextView6 != null) {
                            dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f061230));
                        }
                        ImageView imageView5 = this.l;
                        if (imageView5 != null) {
                            imageView5.setImageResource(R.drawable.__res_0x7f082772);
                        }
                    } else {
                        DmtTextView dmtTextView7 = this.f12487m;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.ConstTextInverse));
                        }
                        ImageView imageView6 = this.l;
                        if (imageView6 != null) {
                            imageView6.setImageResource(R.drawable.__res_0x7f082771);
                        }
                    }
                } else {
                    DmtTextView dmtTextView8 = this.f12487m;
                    if (dmtTextView8 != null) {
                        dmtTextView8.setTextSize(10.0f);
                    }
                    DmtTextView dmtTextView9 = this.f12487m;
                    if (dmtTextView9 != null) {
                        ViewExtensionFunctionsKt.setBold(dmtTextView9, false, true);
                    }
                    ImageView imageView7 = this.l;
                    if (imageView7 != null) {
                        ViewGroup.LayoutParams layoutParams4 = imageView7.getLayoutParams();
                        if (layoutParams4 != null) {
                            float f2 = 8;
                            layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams2 = layoutParams4;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView7, layoutParams2);
                    }
                    DmtTextView dmtTextView10 = this.f12487m;
                    if (dmtTextView10 != null) {
                        dmtTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06122f));
                    }
                    ImageView imageView8 = this.l;
                    if (imageView8 != null) {
                        imageView8.setImageResource(R.drawable.__res_0x7f082773);
                    }
                }
                this.u = false;
            } else {
                if (C225800nF.LIZ) {
                    View view3 = this.e;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    this.u = true;
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    if (iAccountUserServiceUserService != null) {
                        curUser = iAccountUserServiceUserService.getCurUser();
                    } else {
                        curUser = null;
                    }
                    SmartImageView smartImageView = this.f;
                    if (smartImageView != null) {
                        if (curUser != null && (avatarThumb = curUser.getAvatarThumb()) != null) {
                            urlList = avatarThumb.getUrlList();
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    LiveStickerCountView liveStickerCountView = this.g;
                    if (liveStickerCountView != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0828d8);
                        lightenImageRequestBuilderLoad2.into(liveStickerCountView);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    SmartImageView smartImageView2 = this.n;
                    if (smartImageView2 != null) {
                        if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                            i2 = R.drawable.__res_0x7f083121;
                        }
                        smartImageView2.setImageResource(i2);
                    }
                } else {
                    this.u = false;
                    View view4 = this.e;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                }
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RealLiveNoticeStickerView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        int i2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        if ((i & 4) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i2);
        LIZJ(false);
        this.q = System.currentTimeMillis();
        this.r = true;
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = "";
        this.A = "";
    }
}
