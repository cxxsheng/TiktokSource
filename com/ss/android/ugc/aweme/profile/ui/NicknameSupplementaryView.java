package com.ss.android.ugc.aweme.profile.ui;

import X.C058P;
import X.C058Q;
import X.C05E7;
import X.C05E8;
import X.C0XNL;
import X.C2351501GuX;
import X.C2376871HuM;
import X.C540020Kzt;
import X.InterfaceC1508305oc;
import X.InterfaceC2351531Gua;
import X.InterfaceC2351541Gub;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.ui.NicknameSupplementaryView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class NicknameSupplementaryView extends ViewGroup implements InterfaceC2351531Gua {
    public int a;
    public int b;
    public int c;
    public int d;
    public C058P e;
    public C2351501GuX f;
    public InterfaceC1508305oc g;
    public InterfaceC2351541Gub h;

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
    }

    public final int getImageCount() {
        return getChildCount() - 1;
    }

    public final void LIZ() {
        C058P c058p = this.e;
        C058P c058p2 = null;
        if (c058p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addImageBtn");
            c058p = null;
        }
        int i = 0;
        if (getImageCount() >= this.c) {
            i = 8;
        }
        c058p.setVisibility(i);
        C058P c058p3 = this.e;
        if (c058p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addImageBtn");
        } else {
            c058p2 = c058p3;
        }
        c058p2.LIZ(getImageCount());
    }

    public final void setOnImageChangeListener(InterfaceC2351541Gub interfaceC2351541Gub) {
        this.h = interfaceC2351541Gub;
    }

    public final void setSelectImageSourceType(int i) {
        this.d = i;
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
        DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f11b555).show();
        C2351501GuX c2351501GuX = this.f;
        if (c2351501GuX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarPresenter");
            c2351501GuX = null;
        }
        C540020Kzt c540020Kzt = c2351501GuX.e;
        if (c540020Kzt != null) {
            c540020Kzt.dismissProgressDialog();
        }
    }

    public final void setMaxImageCount(int i) {
        if (i > 0) {
            this.c = i;
            C058P c058p = this.e;
            if (c058p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addImageBtn");
                c058p = null;
            }
            c058p.a = i;
            LIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.NicknameSupplementaryView", "com_ss_android_ugc_aweme_profile_ui_NicknameSupplementaryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2351531Gua
    public final void nf1(List<? extends AvatarUri> list) {
        String uri;
        C2351501GuX c2351501GuX = this.f;
        if (c2351501GuX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarPresenter");
            c2351501GuX = null;
        }
        C540020Kzt c540020Kzt = c2351501GuX.e;
        if (c540020Kzt != null) {
            c540020Kzt.dismissProgressDialog();
        }
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            InterfaceC1508305oc interfaceC1508305oc = this.g;
            if (interfaceC1508305oc != null) {
                interfaceC1508305oc.LIZ(null);
                return;
            }
            return;
        }
        for (AvatarUri avatarUri : list) {
            if (avatarUri != null && (uri = avatarUri.getUri()) != null) {
                arrayList.add(uri);
            }
        }
        InterfaceC1508305oc interfaceC1508305oc2 = this.g;
        if (interfaceC1508305oc2 != null) {
            interfaceC1508305oc2.LIZ(arrayList);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C05E7 c05e7 = new C05E7(context);
        if (str != null) {
            c05e7.b = str;
            RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c05e7, R.id.nsz);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(str);
            FrescoHelper.bindImage(remoteImageView, StringBuilderCache.release(sb));
        }
        c05e7.a = new C05E8() { // from class: X.1GuY
            @Override // X.C05E8
            public final void LIZ(C05E7 view) {
                Intrinsics.checkNotNullParameter(view, "view");
                NicknameSupplementaryView nicknameSupplementaryView = this.LIZ;
                nicknameSupplementaryView.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(nicknameSupplementaryView, view);
                nicknameSupplementaryView.LIZ();
                InterfaceC2351541Gub interfaceC2351541Gub = nicknameSupplementaryView.h;
                if (interfaceC2351541Gub != null) {
                    nicknameSupplementaryView.getImageCount();
                    interfaceC2351541Gub.LIZ();
                }
            }
        };
        addView(c05e7, getImageCount());
        LIZ();
        InterfaceC2351541Gub interfaceC2351541Gub = this.h;
        if (interfaceC2351541Gub != null) {
            getImageCount();
            interfaceC2351541Gub.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NicknameSupplementaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 10;
        this.d = 7;
        C058P c058p = new C058P(context);
        this.e = c058p;
        c058p.c = new C058Q() { // from class: X.1GuZ
            @Override // X.C058Q
            public final void LIZ() {
                C2351501GuX c2351501GuX = this.LIZ.f;
                if (c2351501GuX == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarPresenter");
                    c2351501GuX = null;
                }
                int i = this.LIZ.d;
                C540020Kzt c540020Kzt = c2351501GuX.e;
                if (c540020Kzt != null) {
                    c540020Kzt.LJIIJ(i);
                }
            }
        };
        addView(c058p);
        C2351501GuX c2351501GuX = new C2351501GuX();
        c2351501GuX.f = this;
        Activity activity = ViewUtils.getActivity(this);
        WeakHandler weakHandler = new WeakHandler(c2351501GuX);
        QmiHandler.setName2(weakHandler, "MultiAvatarPresenter_initHeadUploadHelper");
        C540020Kzt c540020Kzt = new C540020Kzt(activity, null, weakHandler, c2351501GuX);
        c2351501GuX.e = c540020Kzt;
        c540020Kzt.LIZ = 0;
        c540020Kzt.LIZIZ = 0;
        this.f = c2351501GuX;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = (int) (View.MeasureSpec.getSize(i) - (3 * UIUtils.dip2Px(getContext(), 8.0f)));
        int i3 = size / 4;
        this.a = i3;
        this.b = i3;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4).measure(View.MeasureSpec.makeMeasureSpec(this.a, 1073741824), View.MeasureSpec.makeMeasureSpec(this.b, 1073741824));
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (((getChildCount() / 4) * UIUtils.dip2Px(getContext(), 8.0f)) + (((getChildCount() / 4) + 1) * this.b)), 1073741824));
    }

    public final void LIZJ(InterfaceC1508305oc interfaceC1508305oc, Boolean bool) {
        this.g = interfaceC1508305oc;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C2351501GuX c2351501GuX = this.f;
            if (c2351501GuX == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarPresenter");
                c2351501GuX = null;
            }
            C540020Kzt c540020Kzt = c2351501GuX.e;
            if (c540020Kzt != null) {
                c540020Kzt.LJJIJ();
            }
        }
        ArrayList arrayList = new ArrayList();
        int imageCount = getImageCount();
        for (int i = 0; i < imageCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.NicknameSupplementaryView.SupplementaryImageItemView");
            String str = ((C05E7) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).b;
            if (str != null) {
                arrayList.add(str);
            }
        }
        C2351501GuX c2351501GuX2 = this.f;
        if (c2351501GuX2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarPresenter");
            c2351501GuX2 = null;
        }
        c2351501GuX2.getClass();
        if (c2351501GuX2.e != null && !arrayList.isEmpty()) {
            c2351501GuX2.b = arrayList.size();
            c2351501GuX2.a = 0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                List<C2376871HuM> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C2376871HuM("source", String.valueOf(5)));
                C540020Kzt c540020Kzt2 = c2351501GuX2.e;
                if (c540020Kzt2 != null) {
                    c540020Kzt2.LJIILJJIL(str2, listMutableListOf);
                }
            }
            return;
        }
        InterfaceC2351531Gua interfaceC2351531Gua = c2351501GuX2.f;
        if (interfaceC2351531Gua != null) {
            interfaceC2351531Gua.nf1(null);
        }
    }

    public final void LIZIZ(int i, int i2, Intent intent) {
        C2351501GuX c2351501GuX = this.f;
        if (c2351501GuX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarPresenter");
            c2351501GuX = null;
        }
        C540020Kzt c540020Kzt = c2351501GuX.e;
        if (c540020Kzt != null) {
            c540020Kzt.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int iDip2Px = 0;
        int iDip2Px2 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5).layout(iDip2Px, iDip2Px2, this.a + iDip2Px, this.b + iDip2Px2);
            if (i5 % 4 == 3) {
                iDip2Px2 += this.b + ((int) UIUtils.dip2Px(getContext(), 8.0f));
                iDip2Px = 0;
            } else {
                iDip2Px += this.a + ((int) UIUtils.dip2Px(getContext(), 8.0f));
            }
        }
    }
}
