package com.bytedance.kmp.gamecp.live.impl.teamplay;

import X.C07VH;
import X.C0AHR;
import X.C17VB;
import X.C17VC;
import X.C17VH;
import X.C2483109hS;
import X.C2483209hT;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import Y.AConsumerS130S0100000_43;
import com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage;
import com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class TeamPlayMessageService implements C17VH, C07VH {
    public final C17VC a;
    public final InterfaceC1641590siA b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    /* renamed from: com.bytedance.kmp.gamecp.live.impl.teamplay.TeamPlayMessageService$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, TeamPlayMessageService.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((TeamPlayMessageService) this.receiver).LIZ(interfaceC1638720sdX);
        }
    }

    /* renamed from: com.bytedance.kmp.gamecp.live.impl.teamplay.TeamPlayMessageService$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, TeamPlayMessageService.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((TeamPlayMessageService) this.receiver).LIZ(interfaceC1638720sdX);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.17VI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.17VI, java.lang.Object] */
    public final void LIZ(InterfaceC1638720sdX interfaceC1638720sdX) {
        C17VB.LIZ("TeamPlayMessageService", "onMessage ->>>");
        if (interfaceC1638720sdX instanceof ITeamPlayInfoMessage) {
            Observer observerLIZ = this.a.LIZ();
            ?? r1 = new Object() { // from class: X.17VI

                @SerializedName("method")
                public String LIZ = "";

                @SerializedName("team_info")
                public ITeamPlayInfoMessage LIZIZ;

                @SerializedName("apply_list_info")
                public ITeamPlayApplyListChangeMessage LIZJ;

                public final void LIZ(ITeamPlayApplyListChangeMessage iTeamPlayApplyListChangeMessage) {
                    this.LIZJ = iTeamPlayApplyListChangeMessage;
                }

                public final void LIZJ(ITeamPlayInfoMessage iTeamPlayInfoMessage) {
                    this.LIZIZ = iTeamPlayInfoMessage;
                }

                public final void LIZIZ(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    this.LIZ = str;
                }
            };
            r1.LIZIZ("TeamPlayTeamInfoMessage");
            r1.LIZJ((ITeamPlayInfoMessage) interfaceC1638720sdX);
            observerLIZ.onNext(r1);
            return;
        }
        if (!(interfaceC1638720sdX instanceof ITeamPlayApplyListChangeMessage)) {
            return;
        }
        Observer observerLIZ2 = this.a.LIZ();
        ?? r12 = new Object() { // from class: X.17VI

            @SerializedName("method")
            public String LIZ = "";

            @SerializedName("team_info")
            public ITeamPlayInfoMessage LIZIZ;

            @SerializedName("apply_list_info")
            public ITeamPlayApplyListChangeMessage LIZJ;

            public final void LIZ(ITeamPlayApplyListChangeMessage iTeamPlayApplyListChangeMessage) {
                this.LIZJ = iTeamPlayApplyListChangeMessage;
            }

            public final void LIZJ(ITeamPlayInfoMessage iTeamPlayInfoMessage) {
                this.LIZIZ = iTeamPlayInfoMessage;
            }

            public final void LIZIZ(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.LIZ = str;
            }
        };
        r12.LIZIZ("TeamPlayApplyListChangeMessage");
        r12.LIZ((ITeamPlayApplyListChangeMessage) interfaceC1638720sdX);
        observerLIZ2.onNext(r12);
    }

    public TeamPlayMessageService(C17VC repository, InterfaceC1641590siA commonMessageService) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(commonMessageService, "commonMessageService");
        this.a = repository;
        this.b = commonMessageService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        C17VB.LIZ("TeamPlayMessageService", "init ->>> ");
        C2483209hT c2483209hT = C2483209hT.LIZIZ;
        Lazy lazy = C2483109hS.LIZ;
        Intrinsics.checkNotNullParameter(c2483209hT, "<this>");
        DisposableKt.bind(commonMessageService.i91((C0AHR) C2483109hS.LIZ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 694)), compositeDisposable);
        DisposableKt.bind(commonMessageService.i91((C0AHR) C2483109hS.LIZIZ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 695)), compositeDisposable);
    }
}
