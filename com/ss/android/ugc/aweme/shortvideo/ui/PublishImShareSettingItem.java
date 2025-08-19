package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0GHI;
import X.C0XNL;
import X.C1060503ya;
import X.C1G59;
import Y.AObjectS741S0100000_18;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.geofencing.PublishSettingItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.model.ImShareContactListStruct;
import com.ss.android.ugc.aweme.shortvideo.model.ImShareContactStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishImShareSettingItem extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public int e;
    public final Lazy f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PublishImShareSettingItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void getPermission$annotations() {
    }

    private final List<ImShareContactStruct> getContactList() {
        return (List) this.c.getValue();
    }

    private final List<String> getExcludeUidList() {
        return (List) this.f.getValue();
    }

    private final PublishSettingItem getSettingItem() {
        return (PublishSettingItem) this.a.getValue();
    }

    public final LinearLayout getListContainer() {
        return (LinearLayout) this.b.getValue();
    }

    /* renamed from: getSelectedContactList, reason: collision with other method in class */
    public final Set<ImShareContactStruct> m973getSelectedContactList() {
        return (Set) this.d.getValue();
    }

    public final ImShareContactListStruct getSelectedContactList() {
        ArrayList arrayList = new ArrayList();
        if (this.e != 1 && (!m973getSelectedContactList().isEmpty())) {
            Iterator<T> it = m973getSelectedContactList().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSelectedContactList: ");
        sb.append(this.e);
        sb.append(", ");
        sb.append(arrayList.size());
        C1G59.LJIILJJIL(c0ghi, "publish_im_share", StringBuilderCache.release(sb));
        return new ImShareContactListStruct(arrayList);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PublishImShareSettingItem", "com_ss_android_ugc_aweme_shortvideo_ui_PublishImShareSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, List<? extends User> list) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: ");
        sb.append(i);
        sb.append(", ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        this.e = i;
        getExcludeUidList().clear();
        if (i == 3 && list != null) {
            for (User user : list) {
                List<String> excludeUidList = getExcludeUidList();
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                excludeUidList.add(uid);
            }
        }
        Lazy lazy = PublishImShareManager.LIZ;
    }

    public final void LIZIZ(int i, List<? extends User> list) {
        C1060503ya c1060503ya;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPermissionChanged: ");
        sb.append(i);
        sb.append(", ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        this.e = i;
        getExcludeUidList().clear();
        if (i == 3 && list != null) {
            for (User user : list) {
                List<String> excludeUidList = getExcludeUidList();
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                excludeUidList.add(uid);
            }
        }
        if (getContactList().isEmpty()) {
            return;
        }
        if (i == 1) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        int childCount = getListContainer().getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(getListContainer(), i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1060503ya) && (c1060503ya = (C1060503ya) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                c1060503ya.LIZ(i, getExcludeUidList());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PublishImShareSettingItem(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 156));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 155));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(456));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(457));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(920));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d209d, this, true);
        setVisibility(8);
        getListContainer().setVisibility(8);
        new AObjectS741S0100000_18(this, 1);
    }
}
