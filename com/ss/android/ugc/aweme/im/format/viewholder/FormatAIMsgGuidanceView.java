package com.ss.android.ugc.aweme.im.format.viewholder;

import X.AbstractC1706170uOK;
import X.C0K1Q;
import X.C1706550uOw;
import X.C558270LoE;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatAIMsgGuidanceView extends AbstractC1706170uOK {
    public final Context a;
    public final SessionInfo b;
    public final LifecycleOwner c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public C1706550uOw f10602m;
    public ChatRoomState n;
    public final Function1<ChatRoomState, Unit> o;
    public final Function1<C558270LoE, Unit> p;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1a76;
    }

    @Override // X.AbstractC1706170uOK
    public final void LIZLLL() {
        setVisibility(8);
    }

    @Override // X.AbstractC1706170uOK
    public final void LJ() {
        LiveData<C558270LoE> chatBgChange;
        RecyclerView recyclerView = this.l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.f.getValue();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(new AObjectS171S0100000_34((Function1) this.o, 122));
        }
        ChatRoomRootUIApi chatRoomRootUIApi = (ChatRoomRootUIApi) this.e.getValue();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.removeObserver(new C0K1Q(this.p));
        }
        this.k = false;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        RecyclerView recyclerView = (RecyclerView) parentView;
        this.l = recyclerView;
        this.f10602m = new C1706550uOw(this);
        RecyclerView recyclerView2 = this.l;
        RecyclerView recyclerView3 = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        C1706550uOw c1706550uOw = this.f10602m;
        if (c1706550uOw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guidanceAdapter");
            c1706550uOw = null;
        }
        recyclerView2.setAdapter(c1706550uOw);
        RecyclerView recyclerView4 = this.l;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView3 = recyclerView4;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0213  */
    @Override // X.AbstractC1706170uOK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.im.core.model.Message r15) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.viewholder.FormatAIMsgGuidanceView.LIZJ(com.bytedance.im.core.model.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatAIMsgGuidanceView(ViewStub viewStub, Context context) {
        SessionInfo sessionInfo;
        Context context2;
        Context context3;
        super(viewStub);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        LifecycleOwner lifecycleOwner = null;
        if (viewStub != null && (context3 = viewStub.getContext()) != null) {
            sessionInfo = (SessionInfo) RipsDslKt.getRipsValue(context3, SessionInfo.class, null, RipsScene.ChatRoom);
        } else {
            sessionInfo = null;
        }
        this.b = sessionInfo;
        if (viewStub != null && (context2 = viewStub.getContext()) != null) {
            lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context2, LifecycleOwner.class, null, RipsScene.ChatRoom);
        }
        this.c = lifecycleOwner;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 769));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 770));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 771));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 773));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 775));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 772));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 774));
        this.o = new ALambdaS918S0100000_34(this, 752);
        this.p = new ALambdaS918S0100000_34(this, 751);
    }
}
