package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C039G;
import X.C0O4K;
import X.C1339020kq9;
import X.C1339630kr8;
import X.C1BTA;
import X.C21626919dg;
import X.C788130Up6;
import X.InterfaceC1232240i3v;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.MvInfo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class MPFPublishStickerViewComponent extends BaseComponent<ViewModel> implements InterfaceC1232240i3v {
    public static final /* synthetic */ Collection d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 975));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 976));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 431));

    static {
        ArrayList arrayList = new ArrayList(2);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPublishStickerViewComponent";
    }

    @Override // X.InterfaceC1232240i3v
    public final void lu0(final boolean z) {
        final C21626919dg homeViewModel = (C21626919dg) this.a.getValue();
        final C1339020kq9 publishStickerViewModel = (C1339020kq9) this.b.getValue();
        Intrinsics.checkNotNullParameter(homeViewModel, "homeViewModel");
        Intrinsics.checkNotNullParameter(publishStickerViewModel, "publishStickerViewModel");
        C1BTA.LIZIZ.LJIILIIL(new Runnable(homeViewModel, publishStickerViewModel, z) { // from class: X.0kqI
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1339020kq9 a;
            public final /* synthetic */ boolean b;

            {
                this.a = publishStickerViewModel;
                this.b = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C1339020kq9 c1339020kq9 = this.a;
                boolean z2 = this.b;
                c1339020kq9.c = false;
                c1339020kq9.d = null;
                c1339020kq9.e = null;
                c1339020kq9.a = false;
                c1339020kq9.b = false;
                if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).specialPlusService().couldShowSpecialPlus() && !C2209831BUc.LJIILIIL()) {
                    KeyEvent.Callback callbackLJIIJ = C2209831BUc.LJIIJ("PUBLISH");
                    if (callbackLJIIJ instanceof InterfaceC1339050kqC) {
                        ((InterfaceC1339050kqC) callbackLJIIJ).LJJIL(z2);
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01b6  */
    @Override // X.InterfaceC1232240i3v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void QI(com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.mpf.MPFPublishStickerViewComponent.QI(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.InterfaceC1232240i3v
    public final void Qf0(boolean z, String str, String str2, MvInfo mvInfo) {
        C1339630kr8.LIZJ(z, str, str2, mvInfo);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZIZ(InterfaceC1232240i3v.class, this, "PublishStickerViewAbility");
        } else if (i == 102) {
            final C21626919dg homeViewModel = (C21626919dg) this.a.getValue();
            final C1339020kq9 publishStickerViewModel = (C1339020kq9) this.b.getValue();
            final Fragment fragment = getFragment();
            Intrinsics.checkNotNullParameter(homeViewModel, "homeViewModel");
            Intrinsics.checkNotNullParameter(publishStickerViewModel, "publishStickerViewModel");
            C1BTA.LIZIZ.LJIILIIL(new Runnable() { // from class: X.0kqB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C21626919dg c21626919dg = homeViewModel;
                    final C1339020kq9 c1339020kq9 = publishStickerViewModel;
                    final Fragment fragment2 = fragment;
                    KeyEvent.Callback callbackLJIIJ = C2209831BUc.LJIIJ("PUBLISH");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initPublishSticker tab is IStickerView:");
                    boolean z2 = callbackLJIIJ instanceof InterfaceC1339050kqC;
                    sb.append(z2);
                    sb.append(", tab is IPublishTabView:");
                    sb.append(z2);
                    CrashlyticsWrapper.log("PublishStickerHelper", StringBuilderCache.release(sb));
                    if (z2) {
                        CrashlyticsWrapper.log("PublishStickerHelper", "initPublishSticker setStickerButtonClickListener");
                        InterfaceC1339050kqC interfaceC1339050kqC = (InterfaceC1339050kqC) callbackLJIIJ;
                        interfaceC1339050kqC.setStickerButtonClickListener(new InterfaceC1339060kqD() { // from class: X.0kqA
                            @Override // X.InterfaceC1339060kqD
                            public final void LIZ(String str, MvInfo mvInfo) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("initPublishSticker setStickerButtonClickListener onClick stickerID:");
                                sb2.append(str);
                                CrashlyticsWrapper.log("PublishStickerHelper", StringBuilderCache.release(sb2));
                                C1339020kq9 c1339020kq92 = c1339020kq9;
                                c1339020kq92.c = true;
                                c1339020kq92.d = str;
                                c1339020kq92.e = mvInfo;
                                c1339020kq92.a = true;
                                View viewLJIIJ = C2209831BUc.LJIIJ("PUBLISH");
                                CrashlyticsWrapper.log("PublishStickerHelper", "initPublishSticker setStickerButtonClickListener onClick");
                                if (viewLJIIJ != null) {
                                    viewLJIIJ.performClick();
                                }
                            }
                        });
                        interfaceC1339050kqC.setStickerChangedListener(new InterfaceC1339070kqE() { // from class: X.0kr5
                            @Override // X.InterfaceC1339070kqE
                            public final void LIZ(String str, MvInfo mvInfo, Aweme aweme) {
                                String enterFrom;
                                String str2;
                                Integer numValueOf;
                                String strLIZLLL;
                                InterfaceC1339640kr9 interfaceC1339640kr9;
                                Aweme currentAweme;
                                String str3;
                                User author;
                                String str4;
                                Integer numValueOf2;
                                Boolean boolValueOf;
                                Integer numValueOf3;
                                InterfaceC1339640kr9 interfaceC1339640kr92;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                ActivityResultCaller activityResultCaller = fragment2;
                                String strLIZIZ = null;
                                if ((activityResultCaller instanceof InterfaceC1339640kr9) && (interfaceC1339640kr92 = (InterfaceC1339640kr9) activityResultCaller) != null) {
                                    enterFrom = interfaceC1339640kr92.getEnterFrom();
                                } else {
                                    enterFrom = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                                if (!TextUtils.isEmpty(str)) {
                                    eventMapBuilderNewBuilder.appendParam("prop_id", str);
                                }
                                if (mvInfo != null) {
                                    str2 = mvInfo.id;
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && mvInfo != null && Integer.valueOf(mvInfo.mvType) != null) {
                                    if (mvInfo != null) {
                                        str4 = mvInfo.id;
                                    } else {
                                        str4 = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("mv_id", str4);
                                    if (mvInfo != null) {
                                        numValueOf2 = Integer.valueOf(mvInfo.mvType);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    if (aweme != null) {
                                        boolValueOf = Boolean.valueOf(AwemeUtilKt.LJIILIIL(aweme));
                                        numValueOf3 = Integer.valueOf(aweme.isDynamicTemplate);
                                    } else {
                                        boolValueOf = null;
                                        numValueOf3 = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("mv_type", C1339670krC.LIZ(boolValueOf, numValueOf2, numValueOf3));
                                }
                                eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(c21626919dg.i));
                                if (aweme != null && (author = aweme.getAuthor()) != null) {
                                    numValueOf = Integer.valueOf(author.getFollowStatus());
                                } else {
                                    numValueOf = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
                                eventMapBuilderNewBuilder.appendParam("entrance_position", "bottom");
                                if (aweme != null) {
                                    AwemeAigcStruct awemeAigcStruct = aweme.aigcInfo;
                                    if (awemeAigcStruct != null) {
                                        eventMapBuilderNewBuilder.appendParam("original_prop_id", awemeAigcStruct.originalStickerId);
                                    }
                                    strLIZLLL = AwemeUtilKt.LIZLLL(aweme);
                                } else {
                                    strLIZLLL = null;
                                }
                                eventMapBuilderNewBuilder.appendParamIfNotEmpty("mv_provider", strLIZLLL);
                                if (aweme != null) {
                                    strLIZIZ = AwemeUtilKt.LIZIZ(aweme);
                                }
                                eventMapBuilderNewBuilder.appendParamIfNotEmpty("mv_ability", strLIZIZ);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_cross_trigger_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.mpf.publishsticker.PublishStickerHelper", "com.ss.android.ugc.aweme.tools.external.mpf.publishsticker.PublishStickerHelper$initPublishStickerInner$2", "onChanged", "(Ljava/lang/String;Lcom/ss/ugc/aweme/MvInfo;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                                ActivityResultCaller activityResultCaller2 = fragment2;
                                if ((activityResultCaller2 instanceof InterfaceC1339640kr9) && (interfaceC1339640kr9 = (InterfaceC1339640kr9) activityResultCaller2) != null && (currentAweme = interfaceC1339640kr9.getCurrentAweme()) != null) {
                                    String str5 = C1339610kr6.LIZIZ;
                                    C1339610kr6 c1339610kr6LIZ = C1339620kr7.LIZ();
                                    String aid = currentAweme.getAid();
                                    boolean zLJFF = AwemeExtension.LJFF(currentAweme);
                                    c1339610kr6LIZ.getClass();
                                    if (aid != null) {
                                        if (zLJFF) {
                                            str3 = "sticker_view_today_show_times";
                                        } else {
                                            str3 = "other_anchor_type_sticker_view_today_show_times";
                                        }
                                        String str6 = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
                                        Set<String> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(str6);
                                        Set<String> stringSet = c1339610kr6LIZ.LIZ.getStringSet(str3, setMutableSetOf);
                                        if (stringSet == null) {
                                            stringSet = new HashSet<>();
                                        }
                                        if (stringSet.contains(str6) && stringSet.contains(aid)) {
                                            return;
                                        }
                                        if (stringSet.contains(str6)) {
                                            stringSet.add(aid);
                                            c1339610kr6LIZ.LIZ.storeStringSet(str3, stringSet);
                                        } else {
                                            setMutableSetOf.add(aid);
                                            c1339610kr6LIZ.LIZ.storeStringSet(str3, setMutableSetOf);
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            });
        }
    }
}
