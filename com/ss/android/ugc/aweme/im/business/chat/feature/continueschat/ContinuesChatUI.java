package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat;

import X.C0UU3;
import X.C15NY;
import X.C1721080umN;
import X.C1858640yMF;
import X.C20553215Nv;
import X.C514540Jzt;
import X.InterfaceC1728110uxi;
import X.InterfaceC1861020yQ5;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ContinuesChatUI extends RipsUI<ContinuesChatLogic, C0UU3> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1721080umN actionParam;
    public final Position position;
    public InterfaceC1861020yQ5 streak;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d26fc;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1721080umN getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU3 initialState() {
        return new C0UU3(null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Position {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Position[] $VALUES;
        public static final Position HintHead;
        public static final Position TitleRight;

        public static EnumEntries<Position> getEntries() {
            return $ENTRIES;
        }

        public static Position[] values() {
            return (Position[]) $VALUES.clone();
        }

        static {
            Position position = new Position("TitleRight", 0);
            TitleRight = position;
            Position position2 = new Position("HintHead", 1);
            HintHead = position2;
            Position[] positionArr = {position, position2};
            $VALUES = positionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(positionArr);
        }

        public static Position valueOf(String str) {
            return (Position) Enum.valueOf(Position.class, str);
        }

        public Position(String str, int i) {
        }
    }

    private final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ContinuesChatLogic provideLogic() {
        return new ContinuesChatLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ContinuesChatUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initNewStreakIfNeed(myView, (SessionInfo) getInjectionAware().get(SessionInfo.class, null));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0UU3) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514540Jzt(new ALambdaS918S0100000_34(this, 184)));
    }

    public final void updateNewStreak(boolean z) {
        int i;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILL) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStreak updateNewStreak: ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            interfaceC1861020yQ5.setViewVisibility(i);
        }
    }

    private final void initNewStreakIfNeed(View view, SessionInfo sessionInfo) {
        String str;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILL) {
            return;
        }
        InterfaceC1861020yQ5 interfaceC1861020yQ5LJIILLIIL = C20553215Nv.LIZIZ.LJIILLIIL();
        this.streak = interfaceC1861020yQ5LJIILLIIL;
        if (interfaceC1861020yQ5LJIILLIIL != null) {
            interfaceC1861020yQ5LJIILLIIL.setViewVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r41);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        String conversationId = sessionInfo.getConversationId();
        if (getTitleController().getTitleScene().getValue().LIZ()) {
            str = "chat_half";
        } else if (sessionInfo.isGroupChat()) {
            str = "group_title_bar";
        } else {
            str = "single_title_bar";
        }
        C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, conversationId, str, true, (StreakUIConfigParams) null, 48);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.LIZ(c15ny);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuesChatUI(InterfaceC1728110uxi ripsContext, Position position, C1721080umN actionParam) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(actionParam, "actionParam");
        this.position = position;
        this.actionParam = actionParam;
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
    }
}
