package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0K10;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatScreenSizeLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final Lazy e;
    public DisplayMetrics f;
    public boolean g;
    public int h;

    public final int LJIIZILJ() {
        if (this.h == 0) {
            this.h = LJIILLIIL();
        }
        return this.h;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatScreenSizeLogic.class, "chatPadServiceLogic", "getChatPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onBootFinished() {
        super.onBootFinished();
        ((LiveData) this.e.getValue()).setValue(Integer.valueOf(LJIJI()));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        ChatPadServiceLogic chatPadServiceLogic;
        MutableLiveData<Boolean> mutableLiveData;
        super.onResume();
        if (this.c.isInPadMode() && (chatPadServiceLogic = (ChatPadServiceLogic) this.d.getValue(this, i[0])) != null && (mutableLiveData = chatPadServiceLogic.d) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K10(new ALambdaS918S0100000_34(this, 667)));
        }
    }

    public final int LJIILLIIL() {
        WindowManager windowManager;
        Display defaultDisplay;
        Integer numValueOf;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        Object systemService = ((Context) getInjectionAware().get(Context.class, null)).getSystemService("window");
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (windowManager != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                numValueOf = Integer.valueOf(bounds.width());
            } else {
                return 0;
            }
        } else if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            numValueOf = Integer.valueOf(displayMetrics.widthPixels);
        } else {
            return 0;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r5.getInjectionAware()
            java.lang.Class<androidx.fragment.app.Fragment> r0 = androidx.fragment.app.Fragment.class
            r4 = 0
            java.lang.Object r2 = r1.get(r0, r4)
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.c
            boolean r0 = r0.isInPadMode()
            r3 = 0
            if (r0 == 0) goto L49
            kotlin.properties.ReadOnlyProperty r1 = r5.d
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.i
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r5, r0)
            com.ss.android.ugc.aweme.rips2.RipsServiceLogic r0 = (com.ss.android.ugc.aweme.rips2.RipsServiceLogic) r0
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r0.getInjectionAware()
            java.lang.Class<androidx.fragment.app.Fragment> r0 = androidx.fragment.app.Fragment.class
            java.lang.Object r1 = r1.get(r0, r4)
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            boolean r0 = r1 instanceof X.C1738310vEA
            if (r0 == 0) goto L40
            X.0vEA r1 = (X.C1738310vEA) r1
            android.view.View r0 = r1.f3713t
            if (r0 == 0) goto L40
            int r0 = r0.getMeasuredHeight()
        L3e:
            if (r0 != 0) goto L48
        L40:
            android.content.Context r0 = r2.getContext()
            int r0 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
        L48:
            return r0
        L49:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ImFixScreenUtilsOrientationBugSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L86
            android.content.Context r1 = r2.getContext()
            if (r1 == 0) goto L40
            android.util.DisplayMetrics r0 = r5.f
            if (r0 != 0) goto L7f
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            r5.f = r0
            java.lang.String r0 = "window"
            java.lang.Object r1 = r1.getSystemService(r0)
            boolean r0 = r1 instanceof android.view.WindowManager
            if (r0 == 0) goto L7f
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.view.Display r1 = r1.getDefaultDisplay()
            if (r1 == 0) goto L7f
            android.util.DisplayMetrics r0 = r5.f
            r1.getRealMetrics(r0)
        L7f:
            android.util.DisplayMetrics r0 = r5.f
            if (r0 == 0) goto L40
            int r0 = r0.heightPixels
            goto L3e
        L86:
            android.content.Context r0 = r2.getContext()
            int r0 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.LJIJ():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJI() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r5.getInjectionAware()
            java.lang.Class<androidx.fragment.app.Fragment> r0 = androidx.fragment.app.Fragment.class
            r4 = 0
            java.lang.Object r2 = r1.get(r0, r4)
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.c
            boolean r0 = r0.isInPadMode()
            r3 = 0
            if (r0 == 0) goto L49
            kotlin.properties.ReadOnlyProperty r1 = r5.d
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.i
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r5, r0)
            com.ss.android.ugc.aweme.rips2.RipsServiceLogic r0 = (com.ss.android.ugc.aweme.rips2.RipsServiceLogic) r0
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r0.getInjectionAware()
            java.lang.Class<androidx.fragment.app.Fragment> r0 = androidx.fragment.app.Fragment.class
            java.lang.Object r1 = r1.get(r0, r4)
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            boolean r0 = r1 instanceof X.C1738310vEA
            if (r0 == 0) goto L40
            X.0vEA r1 = (X.C1738310vEA) r1
            android.view.View r0 = r1.f3713t
            if (r0 == 0) goto L40
            int r0 = r0.getMeasuredWidth()
        L3e:
            if (r0 != 0) goto L48
        L40:
            android.content.Context r0 = r2.getContext()
            int r0 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
        L48:
            return r0
        L49:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ImFixScreenUtilsOrientationBugSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L86
            android.content.Context r1 = r2.getContext()
            if (r1 == 0) goto L40
            android.util.DisplayMetrics r0 = r5.f
            if (r0 != 0) goto L7f
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            r5.f = r0
            java.lang.String r0 = "window"
            java.lang.Object r1 = r1.getSystemService(r0)
            boolean r0 = r1 instanceof android.view.WindowManager
            if (r0 == 0) goto L7f
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.view.Display r1 = r1.getDefaultDisplay()
            if (r1 == 0) goto L7f
            android.util.DisplayMetrics r0 = r5.f
            r1.getRealMetrics(r0)
        L7f:
            android.util.DisplayMetrics r0 = r5.f
            if (r0 == 0) goto L40
            int r0 = r0.widthPixels
            goto L3e
        L86:
            android.content.Context r0 = r2.getContext()
            int r0 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.LJIJI():int");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatScreenSizeLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJI(this, ChatPadServiceLogic.class, null);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(747));
        this.g = true;
    }
}
