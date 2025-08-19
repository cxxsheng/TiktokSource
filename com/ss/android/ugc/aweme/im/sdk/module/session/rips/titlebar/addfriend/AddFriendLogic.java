package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.addfriend;

import X.C157D;
import X.C1708080uRP;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1851520yAl;
import X.InterfaceC1856840yJL;
import X.InterfaceC559030LpS;
import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class AddFriendLogic extends BasicRipsLogic<C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Context context;
    public final ReadOnlyProperty messagePagerApi$delegate;

    private final InterfaceC1856840yJL getMessagePagerApi() {
        return (InterfaceC1856840yJL) this.messagePagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AddFriendLogic.class, "messagePagerApi", "getMessagePagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/titlebar/addfriend/MessagePagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void addFriendViewClick() {
        String str;
        int currentPosition = getMessagePagerApi().getCurrentPosition();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getSocialNotice().LJJLI();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        platformAbility.getSocialNotice().LIZLLL();
        C157D socialNotice = platformAbility.getSocialNotice();
        String str2 = "message_tab";
        String str3 = "contact_tab";
        if (currentPosition == 1) {
            socialNotice.LJJLIIIJLJLI();
            str = "message_tab";
        } else {
            socialNotice.LJLL();
            str = "contact_tab";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", str);
        C1866710yZG.LJFF("find_friends", c1849320y7D.builder());
        InterfaceC1851520yAl friends = platformAbility.getFriends();
        Context context = this.context;
        C157D socialNotice2 = platformAbility.getSocialNotice();
        if (currentPosition == 1) {
            socialNotice2.LJJLIIIJLJLI();
            str3 = "message_tab";
        } else {
            socialNotice2.LJLL();
            if (currentPosition != 1) {
                platformAbility.getSocialNotice().LJLL();
                str2 = "contact_tab";
            }
            friends.LJJII(context, -1, str3, str2, "", null);
        }
        platformAbility.getSocialNotice().LJJLIIIJLJLI();
        friends.LJJII(context, -1, str3, str2, "", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddFriendLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.messagePagerApi$delegate = getInjectionAware().LJIIIZ(this, InterfaceC1856840yJL.class, null);
        this.context = (Context) getInjectionAware().get(Context.class, null);
    }
}
