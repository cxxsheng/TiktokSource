package com.ss.android.ugc.aweme.profile.ui;

import X.C0XNL;
import X.C10K4;
import X.C10V0;
import X.C10V1;
import X.C10V4;
import X.C10V6;
import X.C19285910Qk;
import X.C19297110Us;
import X.C19297810Uz;
import X.C1ASF;
import X.C2227308hI;
import X.C373370Edg;
import X.C564520LyJ;
import X.InterfaceC1652306Sg;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.helper.ViewPagerSwitchHelper;
import com.ss.android.ugc.aweme.discover.widget.BannerViewPager;
import com.ss.android.ugc.aweme.experiment.ProfileHeaderCoverLoadOpt;
import com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter;
import com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileBannerLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes33.dex */
public final class ProfileBannerLayout extends FrameLayout {
    public Map<Integer, View> a;
    public ViewPagerSwitchHelper b;
    public ProfileBannerAdapter c;
    public final C19297810Uz d;
    public int e;
    public final C19285910Qk f;
    public boolean[] g;
    public int h;

    public final C10V0 getLoadListener() {
        return null;
    }

    public final void setIsMyProfileInMainTab(boolean z) {
    }

    public final void setLoadListener(C10V0 c10v0) {
    }

    public final BannerViewPager getProfileViewPager() {
        return (BannerViewPager) LIZ(R.id.uwx);
    }

    public final void LIZLLL(float f) {
        C19285910Qk c19285910Qk = this.f;
        c19285910Qk.getClass();
        if (f >= 0.0f && f <= 1.0f) {
            c19285910Qk.LJ = f;
            c19285910Qk.LJFF = 1.0f;
            c19285910Qk.invalidateSelf();
        }
    }

    public final void LJ(float f) {
        LIZ(R.id.uw1).setTranslationY(f);
        LIZ(R.id.uwx).setTranslationY(f);
        LIZ(R.id.uwv).setTranslationY(f);
    }

    public final void setMaskShowOrHide(boolean z) {
        int i;
        View viewLIZ = LIZ(R.id.uw1);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewLIZ.setVisibility(i);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZJ(float f) {
        setScaleX(f);
        setScaleY(f);
        if (f > 0.0f) {
            float f2 = 1.0f / f;
            LIZ(R.id.uwv).setScaleX(f2);
            LIZ(R.id.uwv).setScaleY(f2);
        } else {
            LIZ(R.id.uwv).setScaleX(1.0f);
            LIZ(R.id.uwv).setScaleY(1.0f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.pro182", "com_ss_android_ugc_aweme_profile_ui_ProfileBannerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, X.0Edg] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List<X.10V4>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    public final void setData(C10V1 params) {
        ?? arrayList;
        Integer numValueOf;
        int iHashCode;
        int size;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LJIIJJI = this.d;
        if (this.b == null) {
            this.b = new ViewPagerSwitchHelper((ViewPager) LIZ(R.id.uwx), 3500L);
        }
        C564520LyJ.LIZ(LIZ(R.id.uwx));
        View viewLIZ = LIZ(R.id.uwx);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, null);
        }
        if (this.c == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            this.c = new ProfileBannerAdapter(context, layoutInflaterFrom);
            ViewPager viewPager = (ViewPager) LIZ(R.id.uwx);
            ProfileBannerAdapter profileBannerAdapter = this.c;
            if (profileBannerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
                profileBannerAdapter = null;
            }
            C1ASF c1asf = new C1ASF(profileBannerAdapter);
            c1asf.b = true;
            viewPager.setAdapter(c1asf);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZ(R.id.uwx), null);
            ((ViewPager) LIZ(R.id.uwx)).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.10Ux
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    boolean z;
                    int i2 = (i % this.a.e) + 1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i2);
                    sb.append('/');
                    sb.append(this.a.e);
                    ((TextView) this.a.LIZ(R.id.uwv)).setText(StringBuilderCache.release(sb));
                    ProfileBannerLayout profileBannerLayout = this.a;
                    profileBannerLayout.h = i;
                    boolean[] zArr = profileBannerLayout.g;
                    if (zArr != null && zArr[((i % profileBannerLayout.e) + 1) - 1]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ProfileBannerAdapter profileBannerAdapter2 = null;
                    if (z) {
                        profileBannerLayout.LIZIZ(((i % profileBannerLayout.e) + 1) - 1, null);
                    }
                    ProfileBannerAdapter profileBannerAdapter3 = this.a.c;
                    if (profileBannerAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
                    } else {
                        profileBannerAdapter2 = profileBannerAdapter3;
                    }
                    InterfaceC1652306Sg interfaceC1652306Sg = profileBannerAdapter2.LJJ().LIZLLL;
                    if (interfaceC1652306Sg != null) {
                        interfaceC1652306Sg.LIZJ();
                    }
                }
            });
        }
        try {
            ViewCompat.replaceAccessibilityAction(LIZ(R.id.uwx), AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, "", new AccessibilityViewCommand() { // from class: X.10Uy
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                    Intrinsics.checkNotNullParameter(view, "<unused var>");
                    ProfileBannerAdapter profileBannerAdapter2 = this.LIZ.c;
                    if (profileBannerAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
                        profileBannerAdapter2 = null;
                    }
                    View view2 = profileBannerAdapter2.a;
                    if (view2 != null) {
                        view2.performClick();
                        return true;
                    }
                    return true;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.pro182", "inbanvset", "java/lang/Throwable", ProfileManager.VERSION);
            PandaLog.LIZIZ("ProfileBannerLayout", th.getMessage());
        }
        final ProfileBannerAdapter profileBannerAdapter2 = this.c;
        if (profileBannerAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
            profileBannerAdapter2 = null;
        }
        profileBannerAdapter2.getClass();
        profileBannerAdapter2.d = params;
        final User user = params.LIZ;
        ColorDrawable colorDrawable = profileBannerAdapter2.c;
        if (user == null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C19297110Us.LIZ());
            lightenImageRequestBuilderLoad.LJIIZILJ = colorDrawable;
            arrayList = CollectionsKt__CollectionsJVMKt.listOf(new C10V4(lightenImageRequestBuilderLoad, C19297110Us.LIZLLL(0, null), true, null, null));
        } else {
            arrayList = new ArrayList();
            List<UrlModel> listLIZIZ = C19297110Us.LIZIZ(user);
            if (listLIZIZ != null) {
                int i = 0;
                for (Object obj : listLIZIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final UrlModel urlModel = (UrlModel) obj;
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad2.LJIIZILJ = colorDrawable;
                    lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad2.LIZJ();
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad2.LIZLLL(C10K4.LIZ(700));
                    Intrinsics.checkNotNull(lightenImageRequestBuilderLoad2);
                    Intrinsics.checkNotNull(urlModel);
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (BackgroundMaskOpt.LIZ(user.getUid()) && !C19297110Us.LJFF(user) && (user.getLongVideoStruct() == null || user.getLongVideoStruct().account_type == 0)) {
                        objectRef.element = new C373370Edg();
                        lightenImageRequestBuilderLoad2.loadBitmap(new DummyImageLoadListener() { // from class: com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter$getColorFuture$1
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th2) {
                                C373370Edg<Integer> c373370Edg = objectRef.element;
                                c373370Edg.LIZLLL = th2;
                                Function1<? super Throwable, Unit> function1 = c373370Edg.LIZIZ;
                                if (function1 != null) {
                                    function1.invoke(th2);
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new ProfileBannerAdapter$getColorFuture$1$onCompleted$1(urlModel, user, objectRef, profileBannerAdapter2, bitmap, null), 2, null);
                            }
                        });
                    }
                    C373370Edg c373370Edg = (C373370Edg) objectRef.element;
                    int iLIZLLL = C19297110Us.LIZLLL(i, user);
                    if (ProfileHeaderCoverLoadOpt.LIZ()) {
                        String uri = urlModel.getUri();
                        if (uri != null) {
                            iHashCode = uri.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        numValueOf = Integer.valueOf(iHashCode);
                    } else {
                        numValueOf = null;
                    }
                    arrayList.add(new C10V4(lightenImageRequestBuilderLoad2, iLIZLLL, false, c373370Edg, numValueOf));
                    i = i2;
                }
            }
        }
        profileBannerAdapter2.b = arrayList;
        profileBannerAdapter2.notifyDataSetChanged();
        ProfileBannerAdapter profileBannerAdapter3 = this.c;
        if (profileBannerAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
            profileBannerAdapter3 = null;
        }
        List<C10V4> list = profileBannerAdapter3.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        this.e = size;
        if (size > 1) {
            LIZ(R.id.uwv).setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((((ViewPager) LIZ(R.id.uwx)).getCurrentItem() % this.e) + 1);
            sb.append('/');
            sb.append(this.e);
            ((TextView) LIZ(R.id.uwv)).setText(StringBuilderCache.release(sb));
        } else {
            LIZ(R.id.uwv).setVisibility(8);
        }
        this.h = 0;
        this.g = new boolean[this.e];
        ViewPagerSwitchHelper viewPagerSwitchHelper = null;
        if (params.LIZ == null) {
            LIZIZ(0, null);
        }
        ViewPagerSwitchHelper viewPagerSwitchHelper2 = this.b;
        if (viewPagerSwitchHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchHelper");
        } else {
            viewPagerSwitchHelper = viewPagerSwitchHelper2;
        }
        viewPagerSwitchHelper.setRealCount(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.10Uz] */
    public ProfileBannerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        C19285910Qk c19285910Qk = new C19285910Qk(C19297110Us.LIZJ(), 0.0f);
        this.f = c19285910Qk;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2a2f, this);
        LIZ(R.id.uw1).setVisibility(0);
        LIZ(R.id.uw1).setBackground(c19285910Qk);
        int iLIZ = C19297110Us.LIZ();
        c19285910Qk.LIZIZ = iLIZ;
        c19285910Qk.LIZJ = iLIZ;
        c19285910Qk.LIZLLL = false;
        c19285910Qk.invalidateSelf();
        LayoutParamExtensionsKt.setLayoutGravity(LIZ(R.id.uwv), 8388661);
        LayoutParamExtensionsKt.LJII(PandaViewUtils.LJIIL(101.0f), LIZ(R.id.uwv));
        AppCompatTextView appCompatTextView = (AppCompatTextView) LIZ(R.id.uwv);
        ProfileLargeFontModeUtil.LIZ.getClass();
        appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(11));
        this.d = new C10V6() { // from class: X.10Uz
            @Override // X.C10V6
            public final void LIZ(int i, Integer num) {
                ProfileBannerLayout profileBannerLayout = this.LIZ;
                if (profileBannerLayout.h == i) {
                    profileBannerLayout.LIZIZ(i, num);
                }
                boolean[] zArr = profileBannerLayout.g;
                if (zArr != null) {
                    zArr[i] = true;
                }
            }
        };
    }

    public final void LIZIZ(int i, Integer num) {
        int iIntValue;
        C10V4 c10v4;
        boolean z = false;
        ProfileBannerAdapter profileBannerAdapter = null;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            ProfileBannerAdapter profileBannerAdapter2 = this.c;
            if (profileBannerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
                profileBannerAdapter2 = null;
            }
            List<C10V4> list = profileBannerAdapter2.b;
            if (list != null && (c10v4 = list.get(i)) != null) {
                iIntValue = c10v4.LIZIZ;
            } else {
                iIntValue = 0;
            }
        }
        C19285910Qk c19285910Qk = this.f;
        ProfileBannerAdapter profileBannerAdapter3 = this.c;
        if (profileBannerAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
            profileBannerAdapter3 = null;
        }
        C10V1 c10v1LJJ = profileBannerAdapter3.LJJ();
        if (c10v1LJJ != null && c10v1LJJ.LIZ != null) {
            z = true;
        }
        c19285910Qk.LIZIZ = iIntValue;
        c19285910Qk.LIZJ = iIntValue;
        c19285910Qk.LIZLLL = z;
        c19285910Qk.invalidateSelf();
        LIZ(R.id.uw1).invalidate();
        ProfileBannerAdapter profileBannerAdapter4 = this.c;
        if (profileBannerAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
        } else {
            profileBannerAdapter = profileBannerAdapter4;
        }
        InterfaceC1652306Sg interfaceC1652306Sg = profileBannerAdapter.LJJ().LIZLLL;
        if (interfaceC1652306Sg != null) {
            interfaceC1652306Sg.LJIILIIL(ColorUtils.setAlphaComponent(iIntValue, 255));
        }
    }
}
