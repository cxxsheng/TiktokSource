package com.ss.android.ugc.aweme.longervideo.landscape.split.fragment;

import X.C0XEW;
import X.C0XEX;
import X.C0XH2;
import X.C2376209Cr;
import X.C2376509Cu;
import X.C849290XDg;
import X.C849320XDj;
import X.InterfaceC2376009Cp;
import X.InterfaceC2376409Ct;
import X.InterfaceC849280XDf;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.module.SplitFragmentRootModule;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes14.dex */
public abstract class LandscapeBaseListDataFragment extends AmeBaseFragment implements InterfaceC2376409Ct {
    public InterfaceC2376009Cp c;
    public EzPagingSource<Integer, QModel> e;
    public LandscapeFeedItem f;
    public boolean j;
    public InterfaceC849280XDf k;
    public final QUIManager d = new QUIManager();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 488));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 432));

    @Override // X.InterfaceC2376409Ct
    public void OR() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longervideo/landscape/split/fragment/LandscapeBaseListDataFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LandscapeBaseListDataFragment";
    }

    @Override // X.InterfaceC2376409Ct
    public final void nG() {
        this.k = null;
    }

    @Override // X.InterfaceC2376409Ct
    public C0XH2<Integer> o() {
        return null;
    }

    @Override // X.InterfaceC2376409Ct
    public boolean pH() {
        return false;
    }

    @Override // X.InterfaceC2376409Ct
    public void tryLoadMore() {
    }

    public abstract QUIModule vV();

    public abstract EzPagingSource<Integer, QModel> wV();

    @Override // X.InterfaceC2376409Ct
    public void x0() {
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // X.InterfaceC2376409Ct
    public final List<LandscapeFeedItem> pw() {
        return uV().getData().getData();
    }

    public final C849320XDj uV() {
        return (C849320XDj) this.g.getValue();
    }

    @Override // X.InterfaceC2376409Ct
    public QListDataSource getDataSource() {
        EzPagingSource<Integer, QModel> ezPagingSource = this.e;
        if (ezPagingSource == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSource");
            ezPagingSource = null;
        }
        return new QListDataSourceAdapter(ezPagingSource, uV().hasPre(), uV().hasNext());
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        if (this.j) {
            this.j = false;
            this.d.unbind(vV().getClass());
        }
    }

    public void initVM() {
        C849290XDg c849290XDg = C849290XDg.LIZ;
        EzPagingSource<Integer, QModel> dataSource = this.e;
        if (dataSource == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSource");
            dataSource = null;
        }
        c849290XDg.getClass();
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        C849290XDg.LIZIZ = dataSource;
        uV().observeLoadSuccess(new AnonymousClass1(null));
        uV().h.observe(this, new AObjectS144S0100000_4(this, 168));
    }

    @Override // X.InterfaceC2376409Ct
    public final void T9(C2376209Cr observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.k = observer;
    }

    @Override // X.InterfaceC2376409Ct
    public final void G8(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        uV().d.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context != null) {
            this.d.init(vV(), context, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment$initVM$1", f = "LandscapeBaseListDataFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.LandscapeBaseListDataFragment$initVM$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<EzPagingEvent.Success<LandscapeFeedItem>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LandscapeBaseListDataFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EzPagingEvent.Success<LandscapeFeedItem> success, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String authorUid;
            Aweme aweme;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EzPagingEvent.Success success = (EzPagingEvent.Success) this.L$0;
                List data = success.getData();
                LandscapeBaseListDataFragment landscapeBaseListDataFragment = LandscapeBaseListDataFragment.this;
                if (!(data instanceof Collection) || !data.isEmpty()) {
                    Iterator it = data.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Aweme aweme2 = ((LandscapeFeedItem) it.next()).getAweme();
                        String authorUid2 = null;
                        if (aweme2 != null) {
                            authorUid = aweme2.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        LandscapeFeedItem landscapeFeedItem = landscapeBaseListDataFragment.f;
                        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                            authorUid2 = aweme.getAuthorUid();
                        }
                        if (Intrinsics.areEqual(authorUid, authorUid2)) {
                            if (success instanceof EzPagingEvent.Success.Refresh) {
                                InterfaceC849280XDf interfaceC849280XDf = LandscapeBaseListDataFragment.this.k;
                                if (interfaceC849280XDf != null) {
                                    EzPagingEvent.Success.Refresh refresh = (EzPagingEvent.Success.Refresh) success;
                                    interfaceC849280XDf.LIZ(refresh.getData(), refresh.LIZLLL, refresh.LJ);
                                }
                            } else if (success instanceof C0XEX) {
                                InterfaceC849280XDf interfaceC849280XDf2 = LandscapeBaseListDataFragment.this.k;
                                if (interfaceC849280XDf2 != null) {
                                    C0XEX c0xex = (C0XEX) success;
                                    interfaceC849280XDf2.LIZIZ(c0xex.LIZJ, c0xex.LIZLLL);
                                }
                            } else if (success instanceof C0XEW) {
                                InterfaceC849280XDf interfaceC849280XDf3 = LandscapeBaseListDataFragment.this.k;
                                if (interfaceC849280XDf3 != null) {
                                    C0XEW c0xew = (C0XEW) success;
                                    interfaceC849280XDf3.LIZJ(c0xew.LIZJ, c0xew.LIZLLL);
                                }
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC2376409Ct
    public final void qE(LandscapeFeedItem item) throws JSONException {
        InterfaceC849280XDf interfaceC849280XDf;
        String aid;
        String aid2;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(item, "item");
        LandscapeFeedItem landscapeFeedItem = this.f;
        if (landscapeFeedItem == null) {
            this.f = item;
            return;
        }
        String aid3 = null;
        if (!Intrinsics.areEqual(landscapeFeedItem, item)) {
            LandscapeFeedItem landscapeFeedItem2 = this.f;
            if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = item.getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                this.f = item;
                uV().getData().clear();
                this.d.unbind(SplitFragmentRootModule.class);
                this.d.bind(SplitFragmentRootModule.class, this.f);
                return;
            }
        }
        MutableLiveData<String> mutableLiveData = uV().d;
        Aweme aweme3 = item.getAweme();
        if (aweme3 != null) {
            aid3 = aweme3.getAid();
        }
        mutableLiveData.setValue(aid3);
        List<LandscapeFeedItem> data = uV().getData().getData();
        if ((!data.isEmpty()) && (interfaceC849280XDf = this.k) != null) {
            interfaceC849280XDf.LIZ(data, uV().hasPre(), uV().hasNext());
        }
    }

    @Override // X.InterfaceC2376409Ct
    public void Fz(List items, C2376509Cu mixPreStateBean) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(mixPreStateBean, "mixPreStateBean");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        EzPagingSource<Integer, QModel> ezPagingSourceWV;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f == null || (ezPagingSourceWV = wV()) == null) {
            return;
        }
        this.e = ezPagingSourceWV;
        this.d.bind(vV().getClass(), this.f);
        initVM();
        this.j = true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.d.rootView();
    }
}
