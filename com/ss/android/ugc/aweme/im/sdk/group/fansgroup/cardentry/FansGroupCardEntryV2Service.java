package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.cardentry;

import X.C10W6;
import X.C1847190y3m;
import X.C19408410pj;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import Y.AConsumerS123S0100000_36;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class FansGroupCardEntryV2Service implements InterfaceC19407610pb {
    public static final Lazy<FansGroupCardEntryV2Service> a = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(538));

    @Override // X.InterfaceC19407610pb
    public final boolean LJIIIIZZ() {
        return IMInternalProxy.get().isImReduction();
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
            if (C10W6.LJIL(c19408410pj.LIZJ)) {
                IMLog.i("create self card listener");
                C1847190y3m c1847190y3m = new C1847190y3m() { // from class: X.0y3G
                    public boolean b;

                    {
                        EventBusWrapper.register(this);
                    }

                    @Override // X.C1847190y3m, X.InterfaceC19408910po
                    public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                        this.a = true;
                        IMLog.i("onClearData called, unRegister eventbus");
                        this.b = false;
                        EventBusWrapper.unregister(this);
                    }

                    @Subscribe
                    public final void onRefreshEvent(C1300720jqN event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        this.b = true;
                    }

                    @Subscribe
                    public final void onRefreshEvent(C1830460xcn c1830460xcn) {
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        String str5 = null;
                        if (c1830460xcn != null) {
                            str = c1830460xcn.LIZ;
                        } else {
                            str = null;
                        }
                        if (!Intrinsics.areEqual(str, RefreshFrom.CREATE_FANS_GROUP.getValue())) {
                            if (c1830460xcn != null) {
                                str2 = c1830460xcn.LIZ;
                            } else {
                                str2 = null;
                            }
                            if (!TextUtils.equals(str2, RefreshFrom.DISSOLVE_GROUP.getValue())) {
                                if (c1830460xcn != null) {
                                    str3 = c1830460xcn.LIZ;
                                } else {
                                    str3 = null;
                                }
                                if (!TextUtils.equals(str3, RefreshFrom.EXIT_GROUP.getValue())) {
                                    if (c1830460xcn != null) {
                                        str4 = c1830460xcn.LIZ;
                                    } else {
                                        str4 = null;
                                    }
                                    if (!TextUtils.equals(str4, RefreshFrom.CREATE_GROUP.getValue())) {
                                        if (c1830460xcn != null) {
                                            str5 = c1830460xcn.LIZ;
                                        }
                                        if (!TextUtils.equals(str5, RefreshFrom.MY_GROUP_LIST_SHOW_CHANGE.getValue())) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        this.b = true;
                    }

                    @Override // X.C1847190y3m, X.InterfaceC19408910po
                    public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                        User user;
                        String secUid;
                        IProfileCardEntryView.CardAppearance.CardShowingStyle cardShowingStyle;
                        boolean z3;
                        super.LJIIIZ(c19408410pj2, iProfileCardEntryView2, z, z2, i);
                        User user2 = null;
                        if (c19408410pj2 != null) {
                            user2 = c19408410pj2.LIZJ;
                        }
                        boolean zLJIL = C10W6.LJIL(user2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPageVisibleChanged changeType isSelf ");
                        sb.append(zLJIL);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (z2) {
                            if (zLJIL && z && this.b) {
                                IMLog.i("do refresh local data on resume");
                                if (c19408410pj2 != null && (user = c19408410pj2.LIZJ) != null && (secUid = user.getSecUid()) != null && iProfileCardEntryView2 != null) {
                                    IProfileCardEntryView.CardAppearance showingAreaAndStyle = iProfileCardEntryView2.getShowingAreaAndStyle();
                                    if (showingAreaAndStyle == null || (cardShowingStyle = showingAreaAndStyle.LIZJ) == null) {
                                        cardShowingStyle = IProfileCardEntryView.CardAppearance.CardShowingStyle.LEGACY;
                                    }
                                    boolean z4 = true;
                                    if (cardShowingStyle != IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_ICON && cardShowingStyle != IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_WITH_BACKGROUND) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("the styleType ");
                                    sb2.append(cardShowingStyle);
                                    IMLog.i(StringBuilderCache.release(sb2));
                                    CreatorFansGroupApi.LIZ.getClass();
                                    CreatorFansGroupApi creatorFansGroupApiLIZ = CreatorFansGroupApi.Companion.LIZ();
                                    if (cardShowingStyle == IProfileCardEntryView.CardAppearance.CardShowingStyle.LEGACY) {
                                        z4 = false;
                                    }
                                    Intrinsics.checkNotNullExpressionValue(Single.fromObservable(creatorFansGroupApiLIZ.getCardItemStatusRx(0, secUid, z4)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS102S0110000_34(iProfileCardEntryView2, z3, 12), 48), new AConsumerS123S0100000_36((Function1) AFLambdaS356S0000000_4.get$arr$(379), 48)), "subscribe(...)");
                                }
                                this.b = false;
                            }
                            if (iProfileCardEntryView2 != null) {
                                iProfileCardEntryView2.LJIILLIIL(false);
                            }
                        }
                    }
                };
                iProfileCardEntryView.LJIILLIIL(false);
                return c1847190y3m;
            }
            IMLog.i("create base card listener");
            return new C1847190y3m();
        }
        return null;
    }
}
