package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.C05I4;
import X.C0MPV;
import X.C0MXR;
import X.C0MXW;
import X.C1723450uqC;
import X.C581680Mkt;
import X.C581700Mkv;
import X.InterfaceC1710670uVa;
import X.InterfaceC1710700uVd;
import X.InterfaceC572520MQt;
import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatWallpaperServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public abstract class AbsCellLogic<S extends C05I4, H extends InterfaceC1710670uVa<S>> implements InterfaceC1710700uVd<S> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final CellInteract cellInteract;
    public final InjectionAware injectionAware;
    public final ReadOnlyProperty interaction$delegate;
    public Class<?> mHolderClass;
    public Class<?> mStateClass;
    public boolean realRefresh;
    public final Lazy stateReference$delegate;
    public final InterfaceC572520MQt wallpaperChangeListener;
    public final ReadOnlyProperty wallpaperServiceLogic$delegate;

    @Override // X.InterfaceC1710700uVd
    public void asyncUpdateState() {
    }

    public abstract C0MXR<? extends BaseContent> getSplitData();

    public void onWallpaperChange(boolean z) {
    }

    public final CellInteract getCellInteract() {
        return this.cellInteract;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public InjectionAware getInjectionAware() {
        return this.injectionAware;
    }

    public final boolean getRealRefresh() {
        return this.realRefresh;
    }

    public final Context getContext() {
        return this.cellInteract.LJIILLIIL();
    }

    public final Message getCurrentMessage() {
        return getSplitData().LIZ;
    }

    @Override // X.InterfaceC1710710uVe
    public final String cellName() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.cellInteract.i.getValue();
    }

    public final Fragment getFragment() {
        return (Fragment) this.cellInteract.h.getValue();
    }

    @Override // X.InterfaceC1710710uVe
    public final Class<?> getHolderProvider() {
        Class<?> cls = this.mHolderClass;
        if (cls == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHolderClass");
            return null;
        }
        return cls;
    }

    public final CellInteractionController getInteraction() {
        return (CellInteractionController) this.interaction$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final LifecycleOwner getLifecycleOwner() {
        return (LifecycleOwner) this.cellInteract.j.getValue();
    }

    public final Handler getMainHandler() {
        return (Handler) this.cellInteract.k.getValue();
    }

    public final SessionInfo getSessionInfo() {
        return this.cellInteract.LJ(cellName());
    }

    @Override // X.InterfaceC1710700uVd
    public final C581680Mkt<S> getStateReference() {
        return (C581680Mkt) this.stateReference$delegate.getValue();
    }

    public final ChatWallpaperServiceLogic getWallpaperServiceLogic() {
        return (ChatWallpaperServiceLogic) this.wallpaperServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean isSelfMessage() {
        return getCurrentMessage().isSelf();
    }

    public final S buildStateInternal() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cell is ");
        sb.append(this);
        return (S) C0MPV.LIZ("CellPerf/buildState", StringBuilderCache.release(sb), new ALambdaS844S0100000_13(this, 296));
    }

    public final Conversation getConversation() {
        return C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
    }

    public final boolean isSelfBubbleMessage() {
        if (!getCurrentMessage().isSelf() && !Intrinsics.areEqual(MsgExtKt.LIZ(getCurrentMessage()), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1710700uVd
    public void onCreate() {
        ChatWallpaperServiceLogic wallpaperServiceLogic = getWallpaperServiceLogic();
        if (wallpaperServiceLogic != null) {
            InterfaceC572520MQt l = this.wallpaperChangeListener;
            Intrinsics.checkNotNullParameter(l, "l");
            ((ArrayList) wallpaperServiceLogic.g).add(l);
        }
    }

    @Override // X.InterfaceC1710700uVd
    public void onDestroy() {
        ChatWallpaperServiceLogic wallpaperServiceLogic = getWallpaperServiceLogic();
        if (wallpaperServiceLogic != null) {
            InterfaceC572520MQt l = this.wallpaperChangeListener;
            Intrinsics.checkNotNullParameter(l, "l");
            ((ArrayList) wallpaperServiceLogic.g).remove(l);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbsCellLogic.class, "wallpaperServiceLogic", "getWallpaperServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatWallpaperServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AbsCellLogic.class, "interaction", "getInteraction()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/CellInteractionController;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1710710uVe
    public final void enableRefresh(boolean z) {
        this.realRefresh = z;
    }

    public final void setRealRefresh(boolean z) {
        this.realRefresh = z;
    }

    public final void resumeState(Function1<? super S, ? extends S> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        S sInvoke = block.invoke(getStateReference().LIZ);
        if (!Intrinsics.areEqual(getStateReference().LIZ, sInvoke)) {
            C581680Mkt<S> stateReference = getStateReference();
            stateReference.getClass();
            Intrinsics.checkNotNullParameter(sInvoke, "<set-?>");
            stateReference.LIZ = sInvoke;
        }
    }

    public final void setState(Function1<? super S, ? extends S> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        S sInvoke = block.invoke(getStateReference().LIZ);
        if (!Intrinsics.areEqual(getStateReference().LIZ, sInvoke)) {
            C581680Mkt<S> stateReference = getStateReference();
            stateReference.getClass();
            Intrinsics.checkNotNullParameter(sInvoke, "<set-?>");
            stateReference.LIZ = sInvoke;
            if (this.realRefresh) {
                CellInteractionController interaction = getInteraction();
                CellInteract cellInteract = this.cellInteract;
                Class<?> cls = sInvoke.getClass();
                Intrinsics.checkNotNullParameter(cls, "<this>");
                interaction.requestRefresh(cellInteract, new C581700Mkv(cls, null), false);
            }
        }
    }

    public final void setClass(Class<?> stateClass, Class<?> holderClass) {
        Intrinsics.checkNotNullParameter(stateClass, "stateClass");
        Intrinsics.checkNotNullParameter(holderClass, "holderClass");
        this.mStateClass = stateClass;
        this.mHolderClass = holderClass;
    }

    public AbsCellLogic(InjectionAware injectionAware, CellInteract cellInteract) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(cellInteract, "cellInteract");
        this.injectionAware = injectionAware;
        this.cellInteract = cellInteract;
        this.wallpaperServiceLogic$delegate = getInjectionAware().LJI(this, ChatWallpaperServiceLogic.class, null);
        this.stateReference$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 297));
        this.interaction$delegate = getInjectionAware().LJIIIZ(this, CellInteractionController.class, null);
        this.wallpaperChangeListener = new InterfaceC572520MQt(this) { // from class: X.0Mku
            public final /* synthetic */ AbsCellLogic<S, H> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC572520MQt
            public final void LIZ(boolean z) {
                this.LIZ.onWallpaperChange(z);
            }
        };
    }

    public final void setState(Function1<? super S, ? extends S> block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        S sInvoke = block.invoke(getStateReference().LIZ);
        if (!Intrinsics.areEqual(getStateReference().LIZ, sInvoke)) {
            C581680Mkt<S> stateReference = getStateReference();
            stateReference.getClass();
            Intrinsics.checkNotNullParameter(sInvoke, "<set-?>");
            stateReference.LIZ = sInvoke;
            if (this.realRefresh) {
                CellInteractionController interaction = getInteraction();
                CellInteract cellInteract = this.cellInteract;
                Class<?> cls = sInvoke.getClass();
                Intrinsics.checkNotNullParameter(cls, "<this>");
                interaction.requestRefresh(cellInteract, new C581700Mkv(cls, null), z);
            }
        }
    }

    @Override // X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }
}
