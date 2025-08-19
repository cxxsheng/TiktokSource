package com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node;

import X.AbstractC1405510mZO;
import X.C1402430mUQ;
import X.C1404410mXc;
import X.C1405480mZL;
import X.C1405530mZQ;
import X.InterfaceC1404360mXX;
import X.InterfaceC1406050maG;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.bytedance.ies.ezdatanode.state.DataNodeState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class MomentDraftDataNode extends AbstractC1405510mZO<C1405530mZQ, C1402430mUQ> {
    public final IMomentPublishManager LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public final MomentDraftDataNode$loginOrLogoutListener$1 LJIJ;

    @Override // X.AbstractC1405510mZO
    public final int LJJIJLIJ() {
        return this.LJIIZILJ;
    }

    @Override // X.AbstractC1405510mZO
    public final boolean LJJIJL() {
        if (this.LJIIZILJ >= this.LJIILIIL.LJIIIZ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode, X.InterfaceC1405990maA
    public final void reset() {
        if (this.LJIILLIIL) {
            this.LJIIZILJ = 0;
            super.reset();
            this.LJIILLIIL = false;
        }
    }

    @Override // X.AbstractC1405510mZO, com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final void LJJIFFI() {
        super.LJJIFFI();
        LJFF(new InterfaceC1406050maG() { // from class: X.0mZc
            @Override // X.InterfaceC1406050maG
            public final void LIZ(String tag, DataNodeState prevState, DataNodeState curState) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(prevState, "prevState");
                Intrinsics.checkNotNullParameter(curState, "curState");
                if (prevState == DataNodeState.LOADING && curState == DataNodeState.IDLE) {
                    this.LIZ.finish();
                }
            }
        });
        EventBusWrapper.register(this);
        AccountProxyService.get().addLoginOrLogoutListener(this.LJIJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentDraftDataNode$loginOrLogoutListener$1] */
    public MomentDraftDataNode(C1405480mZL<C1405530mZQ, C1402430mUQ> config) {
        InterfaceC1404360mXX momentComponentService;
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        MomentPublishManager momentPublishManager = null;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService();
        if (iCloseFriendsExternalServiceCloseFriendsExternalService != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != null) {
            momentComponentService.LIZ();
            momentPublishManager = MomentPublishManager.LIZ;
        }
        this.LJIILL = momentPublishManager;
        new CompositeDisposable();
        this.LJIJ = new IAccountService.ILoginOrLogoutListener() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentDraftDataNode$loginOrLogoutListener$1
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MomentDraftDataNode";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (!z) {
                    return;
                }
                if (i != 1 && i != 2) {
                    return;
                }
                MomentDraftDataNode momentDraftDataNode = this.a;
                momentDraftDataNode.LJIILLIIL = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("account switch or account login, type: ");
                sb.append(i);
                StringBuilderCache.release(sb);
                if (momentDraftDataNode.LJJ()) {
                    momentDraftDataNode.LJJI(DataNodeMutationType.RESET);
                }
                momentDraftDataNode.reset();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MomentDraftDataNode$loginOrLogoutListener$1$onAccountResult$1(this.a, null), 3, null);
            }
        };
    }

    @Subscribe
    public final void onMomentDraftDeleteEvent(C1404410mXc event) {
        C1402430mUQ c1402430mUQ;
        Intrinsics.checkNotNullParameter(event, "event");
        IMomentPublishModel iMomentPublishModel = event.LIZ;
        List<C1402430mUQ> items = getItems();
        ListIterator<C1402430mUQ> listIterator = items.listIterator(items.size());
        while (true) {
            c1402430mUQ = null;
            String publishId = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            C1402430mUQ c1402430mUQPrevious = listIterator.previous();
            String publishId2 = iMomentPublishModel.getPublishId();
            IMomentPublishModel iMomentPublishModel2 = c1402430mUQPrevious.LIZJ;
            if (iMomentPublishModel2 != null) {
                publishId = iMomentPublishModel2.getPublishId();
            }
            if (TextUtils.equals(publishId2, publishId)) {
                c1402430mUQ = c1402430mUQPrevious;
                break;
            }
        }
        C1402430mUQ c1402430mUQ2 = c1402430mUQ;
        if (c1402430mUQ2 != null) {
            LJIILLIIL(c1402430mUQ2);
        }
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final Object LJJIII(Continuation<? super List<? extends C1402430mUQ>> continuation) {
        List arrayList;
        IMomentPublishModel iMomentPublishModelConvert2MomentModel;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        ICloseFriendsConvertor closeFriendsConvertor;
        Observable observableLoadDraft$default;
        Observable observableSubscribeOn;
        List list;
        this.LJIIZILJ++;
        IMomentPublishManager iMomentPublishManager = this.LJIILL;
        if (iMomentPublishManager == null || (observableLoadDraft$default = IMomentPublishManager.DefaultImpls.loadDraft$default(iMomentPublishManager, false, 1, null)) == null || (observableSubscribeOn = observableLoadDraft$default.subscribeOn(Schedulers.io())) == null || (list = (List) observableSubscribeOn.blockingFirst()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList();
        }
        List<AwemeDraft> listQueryMomentDraft = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getQueryService().queryMomentDraft();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listQueryMomentDraft, 10));
        for (AwemeDraft awemeDraft : listQueryMomentDraft) {
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            if (orDefault$default != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orDefault$default.closeFriendsExternalService()) != null && (closeFriendsConvertor = iCloseFriendsExternalServiceCloseFriendsExternalService.getCloseFriendsConvertor()) != null) {
                iMomentPublishModelConvert2MomentModel = closeFriendsConvertor.convert2MomentModel(awemeDraft);
            } else {
                iMomentPublishModelConvert2MomentModel = null;
            }
            arrayList2.add(iMomentPublishModelConvert2MomentModel);
        }
        arrayList.addAll(CollectionsKt___CollectionsKt.filterNotNull(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((IMomentPublishModel) obj).getState() != MomentPublishState.SUCCESS) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            IMomentPublishModel iMomentPublishModel = (IMomentPublishModel) it.next();
            C1402430mUQ c1402430mUQ = new C1402430mUQ();
            c1402430mUQ.LIZJ = iMomentPublishModel;
            arrayList4.add(c1402430mUQ);
        }
        return arrayList4;
    }
}
