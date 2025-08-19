package com.ss.android.ugc.aweme.social.edit;

import X.C1368260lbJ;
import X.C1368780lc9;
import X.C2268221DjV;
import X.C410370FwG;
import X.InterfaceC1368210lbE;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS121S0300000_12;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.filter.FilterBean;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class EditComposerFilterParser {
    public final String LIZ;

    public EditComposerFilterParser(String str) {
        this.LIZ = str;
    }

    public final Object LIZ(final Activity activity, CompositeDisposable compositeDisposable, final String str, Continuation<? super FilterBean> continuation) {
        boolean z;
        final InterfaceC1368210lbE interfaceC1368210lbELJI;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        String str2 = this.LIZ;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        } else {
            if (Intrinsics.areEqual("close_friends_moment", str)) {
                interfaceC1368210lbELJI = C2268221DjV.LIZ().LJIILJJIL().LJI();
            } else {
                interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
            }
            try {
                compositeDisposable.add(interfaceC1368210lbELJI.LIZIZ().subscribe(new AConsumerS104S0100000_17(new Function1<C1368260lbJ, Unit>() { // from class: com.ss.android.ugc.aweme.social.edit.EditComposerFilterParser$parseFilter$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1368260lbJ c1368260lbJ) throws InterruptedException {
                        Object obj;
                        Object next;
                        List<C1368780lc9> list = c1368260lbJ.LIZ;
                        EditComposerFilterParser editComposerFilterParser = this;
                        Iterator<T> it = list.iterator();
                        while (true) {
                            obj = null;
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(String.valueOf(((C1368780lc9) next).LIZ), editComposerFilterParser.LIZ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1368780lc9 c1368780lc9 = (C1368780lc9) next;
                        if (c1368780lc9 != null) {
                            interfaceC1368210lbELJI.LIZ(c1368780lc9).blockingSubscribe();
                        }
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        MutableLiveData mutableLiveDataC9 = interfaceC1368210lbELJI.LJIIL().C9();
                        if (!C410370FwG.LIZ((Collection) mutableLiveDataC9.getValue())) {
                            List list2 = (List) interfaceC1368210lbELJI.LJIIL().C9().getValue();
                            if (list2 != null) {
                                EditComposerFilterParser editComposerFilterParser2 = this;
                                Iterator it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    Object next2 = it2.next();
                                    if (Intrinsics.areEqual(String.valueOf(((FilterBean) next2).getId()), editComposerFilterParser2.LIZ)) {
                                        obj = next2;
                                        break;
                                    }
                                }
                            }
                            Continuation<FilterBean> continuation2 = safeContinuation;
                            Result.m1866constructorimpl(obj);
                            continuation2.resumeWith(obj);
                        } else {
                            AObjectS121S0300000_12 aObjectS121S0300000_12 = new AObjectS121S0300000_12(objectRef, safeContinuation, this, 0);
                            if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && Intrinsics.areEqual(str, "close_friends_moment")) {
                                mutableLiveDataC9.observeForever(aObjectS121S0300000_12);
                            } else {
                                Activity activity2 = activity;
                                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                mutableLiveDataC9.observe((ComponentActivity) activity2, aObjectS121S0300000_12);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 11)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.edi.edi44", "pafil", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
