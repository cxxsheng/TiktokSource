package com.ss.android.ugc.aweme.mix.refactor.extension.component;

import X.C2002107m4;
import X.InterfaceC2137908Ja;
import Y.AConsumerS120S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.PlayletIAATaskComponent;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideResponse;
import com.ss.android.ugc.aweme.payment.trackevent.ContentType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletIAATaskComponent extends AbsCompilationComponent {
    public final String e;
    public Disposable f;
    public DialogFragment g;
    public DoubleBallLoadingDialog h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStop() {
        LJIIIZ();
    }

    public final void LJIIIZ() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        DialogFragment dialogFragment = this.g;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        this.g = null;
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.h;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        this.h = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletIAATaskComponent(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.e = "PlayletIAATaskComponent";
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(detailFeedContext, 631));
    }

    public final HashMap<String, String> LJIIIIZZ(Aweme aweme) {
        String mixId;
        String str;
        String str2;
        String aid;
        String authorUid;
        String string;
        String playletFromGroupId;
        String eventType;
        String previousPage;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        EntertainmentProductStruct entertainmentProductStruct;
        EntertainmentProductStruct entertainmentProductStruct2;
        HashMap<String, String> map = new HashMap<>();
        String str3 = "";
        if (aweme == null || (mixId = aweme.getMixId()) == null) {
            mixId = "";
        }
        map.put("ce_content_id", mixId);
        if (aweme == null || (entertainmentProductStruct2 = aweme.entertainmentProductInfo) == null || (str = entertainmentProductStruct2.productIdStr) == null) {
            str = "";
        }
        map.put("ce_spu_id", str);
        if (aweme == null || (entertainmentProductStruct = aweme.entertainmentProductInfo) == null || (str2 = entertainmentProductStruct.skuIdStr) == null) {
            str2 = "";
        }
        map.put("ce_sku_id", str2);
        map.put("ce_content_type", ContentType.MIX.getValue());
        map.put("is_playlet_compilation", ProfileManager.VERSION);
        Aweme awemeLIZJ = LIZJ();
        if (awemeLIZJ == null || (aid = awemeLIZJ.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        Aweme awemeLIZJ2 = LIZJ();
        if (awemeLIZJ2 == null || (authorUid = awemeLIZJ2.getAuthorUid()) == null) {
            authorUid = "";
        }
        map.put("author_id", authorUid);
        Aweme awemeLIZJ3 = LIZJ();
        if (awemeLIZJ3 == null || (mixInfo = awemeLIZJ3.getMixInfo()) == null || (mixStatisStruct = mixInfo.statis) == null || (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
            string = "0";
        }
        map.put("episode_rank", string);
        Aweme awemeLIZJ4 = LIZJ();
        if (awemeLIZJ4 == null || (playletFromGroupId = awemeLIZJ4.getPlayletFromGroupId()) == null) {
            playletFromGroupId = "";
        }
        map.put("from_group_id", playletFromGroupId);
        CompilationPageParam compilationPageParamLJII = LJII();
        if (compilationPageParamLJII == null || (eventType = compilationPageParamLJII.getEventType()) == null) {
            eventType = "";
        }
        map.put("enter_from", eventType);
        CompilationPageParam compilationPageParamLJII2 = LJII();
        if (compilationPageParamLJII2 != null && (previousPage = compilationPageParamLJII2.getPreviousPage()) != null) {
            str3 = previousPage;
        }
        map.put("previous_page", str3);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.afterOnViewCreated(view, bundle);
        FragmentActivity activity = getDetailFeedContext().getActivity();
        FragmentActivity fragmentActivity = null;
        if (!(activity instanceof FragmentActivity)) {
            activity = null;
        }
        if (activity instanceof LifecycleOwner) {
            fragmentActivity = activity;
        }
        if (activity != null && fragmentActivity != null) {
            C2002107m4.Yk1(activity, fragmentActivity, new InterfaceC2137908Ja() { // from class: X.0u4v
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    Aweme awemeLIZJ;
                    MixStruct mixInfo;
                    Aweme awemeLIZJ2;
                    MixStruct mixInfo2;
                    String uid;
                    String mixCompilationPlayMethod;
                    String mixCompilationPlayMethod2;
                    long j;
                    Observable<PlayletDetailGuideResponse> observableSubscribeOn;
                    Observable<PlayletDetailGuideResponse> observableObserveOn;
                    MixStatisStruct mixStatisStruct;
                    User author;
                    PlayletIAATaskComponent playletIAATaskComponent = this.a;
                    playletIAATaskComponent.LJIIIZ();
                    if (aweme != null && (awemeLIZJ = playletIAATaskComponent.LIZJ()) != null && (mixInfo = awemeLIZJ.getMixInfo()) != null && C1699130uCy.LJIJ(mixInfo) && (awemeLIZJ2 = playletIAATaskComponent.LIZJ()) != null && (mixInfo2 = awemeLIZJ2.getMixInfo()) != null && mixInfo2.isIaa == 1) {
                        Aweme awemeLIZJ3 = playletIAATaskComponent.LIZJ();
                        Disposable disposableSubscribe = null;
                        if (awemeLIZJ3 != null && (author = awemeLIZJ3.getAuthor()) != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                            CompilationPageParam compilationPageParamLJII = playletIAATaskComponent.LJII();
                            if (compilationPageParamLJII != null) {
                                mixCompilationPlayMethod = compilationPageParamLJII.getMixCompilationPlayMethod();
                            } else {
                                mixCompilationPlayMethod = null;
                            }
                            if (!Intrinsics.areEqual(mixCompilationPlayMethod, "click")) {
                                CompilationPageParam compilationPageParamLJII2 = playletIAATaskComponent.LJII();
                                if (compilationPageParamLJII2 != null) {
                                    mixCompilationPlayMethod2 = compilationPageParamLJII2.getMixCompilationPlayMethod();
                                } else {
                                    mixCompilationPlayMethod2 = null;
                                }
                                if (!Intrinsics.areEqual(mixCompilationPlayMethod2, "default") && !C1694520u5X.LIZIZ.LJIIJJI(aweme)) {
                                    String mixId = aweme.getMixId();
                                    String aid = aweme.getAid();
                                    MixStruct mixInfo3 = aweme.getMixInfo();
                                    if (mixInfo3 != null && (mixStatisStruct = mixInfo3.statis) != null) {
                                        j = mixStatisStruct.currentEpisode;
                                    } else {
                                        j = 0;
                                    }
                                    if (mixId != null && aid != null) {
                                        Disposable disposable = playletIAATaskComponent.f;
                                        if (disposable != null) {
                                            disposable.dispose();
                                        }
                                        playletIAATaskComponent.f = null;
                                        Observable<PlayletDetailGuideResponse> playletDetailGuide = C1693260u3V.LIZIZ.getPlayletDetailGuide(mixId, aid, j, null, 0L, 0, null, 0L, 0);
                                        if (playletDetailGuide != null && (observableSubscribeOn = playletDetailGuide.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(playletIAATaskComponent, 419), 60), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(playletIAATaskComponent, 420), 60));
                                        }
                                        playletIAATaskComponent.f = disposableSubscribe;
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
    }
}
