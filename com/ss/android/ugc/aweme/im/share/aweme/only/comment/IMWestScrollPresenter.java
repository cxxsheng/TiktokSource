package com.ss.android.ugc.aweme.im.share.aweme.only.comment;

import X.AbstractC1069060doj;
import X.C03LQ;
import X.C1064890di0;
import X.C1065100diL;
import X.C1065130diO;
import X.C1069070dok;
import Y.ASListenerS15S0100000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.relations.core.CommonListUserChatViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class IMWestScrollPresenter extends C1065100diL {
    public final List<View> c = new ArrayList();
    public C1064890di0 d;
    public RecyclerView e;

    @Override // X.C1065100diL
    public final C1065130diO V(C1069070dok panelModel) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        return new C1065130diO(this.a, getQContext().context(), panelModel) { // from class: X.0diN
            @Override // X.C1065130diO
            public final void LLLLIL(C1065140diP holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            @Override // X.C1065130diO, androidx.recyclerview.widget.RecyclerView.Adapter
            public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                LLLLIL((C1065140diP) viewHolder);
            }

            @Override // X.C1065130diO, androidx.recyclerview.widget.RecyclerView.Adapter
            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                return onCreateViewHolder(i, viewGroup);
            }

            @Override // X.C1065130diO
            /* renamed from: LLLLJI */
            public final C1065140diP onCreateViewHolder(int i, ViewGroup parent) {
                QModel qModel;
                AbstractC1069140dor abstractC1069140dor;
                Intrinsics.checkNotNullParameter(parent, "parent");
                QUIManager qUIManager = new QUIManager();
                qUIManager.init(this.a.get(i), this.b, true);
                qUIManager.bind(this.a.get(i).getClass(), this.c);
                QIPresenter qIPresenterPresenter = this.a.get(i).presenter();
                if (qIPresenterPresenter != null && (qModel = (QModel) ((LinkedHashMap) this.c.j).get(qIPresenterPresenter)) != null && (qModel instanceof AbstractC1069140dor) && (abstractC1069140dor = (AbstractC1069140dor) qModel) != null) {
                    abstractC1069140dor.setPos(i);
                }
                return new C1065140diP(qUIManager);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(list, context, panelModel);
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(panelModel, "model");
            }
        };
    }

    @Override // X.C1065100diL
    public final void W(C1069070dok panelModel, RecyclerView recycleView, List<? extends QUIModule> qUIModuleList) {
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment;
        IExternalContactService contactService;
        CommonListUserChatViewModel commonListUserChatViewModelLJIIIIZZ;
        MutableLiveData<IMContact> mutableLiveData;
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
        Intrinsics.checkNotNullParameter(qUIModuleList, "qUIModuleList");
        if (panelModel instanceof C1064890di0) {
            C1064890di0 c1064890di0 = (C1064890di0) panelModel;
            this.d = c1064890di0;
            this.e = recycleView;
            List<View> list = this.c;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(qUIModuleList, 10));
            for (QUIModule qUIModule : qUIModuleList) {
                QUIManager qUIManager = new QUIManager();
                qUIManager.init(qUIModule, (Context) getQContext().activity(), true);
                qUIManager.bind(qUIModule.getClass(), c1064890di0);
                arrayList.add(qUIManager.rootView());
            }
            ((ArrayList) list).addAll(arrayList);
            recycleView.addOnScrollListener(new ASListenerS15S0100000_24(this, 8));
            C1064890di0 c1064890di02 = this.d;
            if (c1064890di02 != null && (abstractC1069060doj = c1064890di02.l) != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (contactService = IMProxy.get().getContactService()) != null && (commonListUserChatViewModelLJIIIIZZ = contactService.LJIIIIZZ(dialogFragment)) != null && (mutableLiveData = commonListUserChatViewModelLJIIIIZZ.c) != null) {
                mutableLiveData.observe(dialogFragment, new C03LQ(new ALambdaS908S0100000_24(this, 526)));
            }
        }
    }
}
