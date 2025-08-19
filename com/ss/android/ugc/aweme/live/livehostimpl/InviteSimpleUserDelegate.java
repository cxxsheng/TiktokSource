package com.ss.android.ugc.aweme.live.livehostimpl;

import X.C2250901Cwf;
import X.C2250941Cwj;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;

/* loaded from: classes44.dex */
public final class InviteSimpleUserDelegate implements IMiddlewareHostSocial.InviteFriendsConfig.Friend {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public final C2250901Cwf LIZ;
    public final boolean LIZIZ;
    public final KMutableProperty0 LIZJ;
    public final KMutableProperty0 LIZLLL;

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig.Friend
    public final boolean isNormalUser() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig.Friend
    public final String getUid() {
        KMutableProperty0 kMutableProperty0 = this.LIZJ;
        KProperty<Object>[] kPropertyArr = LJ;
        MutablePropertyReference0Impl mutablePropertyReference0Impl = (MutablePropertyReference0Impl) kMutableProperty0;
        Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl, "<this>");
        return (String) mutablePropertyReference0Impl.get();
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig.Friend
    public final Boolean isOnline() {
        KMutableProperty0 kMutableProperty0 = this.LIZLLL;
        KProperty<Object>[] kPropertyArr = LJ;
        MutablePropertyReference0Impl mutablePropertyReference0Impl = (MutablePropertyReference0Impl) kMutableProperty0;
        Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl, "<this>");
        return (Boolean) mutablePropertyReference0Impl.get();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InviteSimpleUserDelegate.class, "uid", "getUid()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InviteSimpleUserDelegate.class, "isOnline", "isOnline()Ljava/lang/Boolean;", 0);
        Reflection.property1(propertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(InviteSimpleUserDelegate.class, "isMutualStatus", "isMutualStatus()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InviteSimpleUserDelegate.class, "isTogetherStatus", "isTogetherStatus()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InviteSimpleUserDelegate.class, "togetherDays", "getTogetherDays()I", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InviteSimpleUserDelegate.class, "isFirstInvite", "isFirstInvite()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl5);
        LJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, mutablePropertyReference1Impl, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostSocial.InviteFriendsConfig.Friend
    public final void setEnableInvite(Boolean bool) {
        C2250941Cwj c2250941Cwj = this.LIZ.LJ;
        if (c2250941Cwj == null) {
            c2250941Cwj = new C2250941Cwj();
            this.LIZ.LJ = c2250941Cwj;
        }
        c2250941Cwj.LIZ = bool;
    }

    public InviteSimpleUserDelegate(final C2250901Cwf simpleUser) {
        Intrinsics.checkNotNullParameter(simpleUser, "simpleUser");
        this.LIZ = simpleUser;
        this.LIZIZ = !TextUtils.isEmpty(simpleUser.LIZ);
        this.LIZJ = new MutablePropertyReference0Impl(simpleUser) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.InviteSimpleUserDelegate$uid$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2250901Cwf) this.receiver).LIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                C2250901Cwf c2250901Cwf = (C2250901Cwf) this.receiver;
                String str = (String) obj;
                c2250901Cwf.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c2250901Cwf.LIZ = str;
            }
        };
        this.LIZLLL = new MutablePropertyReference0Impl(simpleUser) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.InviteSimpleUserDelegate.isOnline.2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2250901Cwf) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2250901Cwf) this.receiver).LIZIZ = (Boolean) obj;
            }
        };
        new MutablePropertyReference0Impl(simpleUser) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.InviteSimpleUserDelegate$isMutualStatus$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2250901Cwf) this.receiver).LJI;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                C2250901Cwf c2250901Cwf = (C2250901Cwf) this.receiver;
                String str = (String) obj;
                c2250901Cwf.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c2250901Cwf.LJI = str;
            }
        };
        new MutablePropertyReference0Impl(simpleUser) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.InviteSimpleUserDelegate$isTogetherStatus$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2250901Cwf) this.receiver).LJII;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                C2250901Cwf c2250901Cwf = (C2250901Cwf) this.receiver;
                String str = (String) obj;
                c2250901Cwf.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c2250901Cwf.LJII = str;
            }
        };
        new MutablePropertyReference0Impl(simpleUser) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.InviteSimpleUserDelegate$togetherDays$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Integer.valueOf(((C2250901Cwf) this.receiver).LJIIIIZZ);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2250901Cwf) this.receiver).LJIIIIZZ = ((Number) obj).intValue();
            }
        };
        new MutablePropertyReference0Impl(simpleUser) { // from class: com.ss.android.ugc.aweme.live.livehostimpl.InviteSimpleUserDelegate$isFirstInvite$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2250901Cwf) this.receiver).LJIIIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                C2250901Cwf c2250901Cwf = (C2250901Cwf) this.receiver;
                String str = (String) obj;
                c2250901Cwf.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c2250901Cwf.LJIIIZ = str;
            }
        };
    }
}
