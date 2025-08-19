package com.ss.android.ugc.aweme.homepage.popview.registry;

import X.AbstractC19823412aT;
import X.AbstractC2243321CkR;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.C11HM;
import X.C2243311CkQ;
import X.C2243471Ckg;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog.source.PopViewTriggerIdentifyKt;
import com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.LynxDynamicPopViewTask;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DynamicPopViewRegistry implements IPizzaPopViewRegistry {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final Trigger LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final AbstractC856610XcG LJ;

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return this.LJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return this.LIZIZ;
    }

    public DynamicPopViewRegistry(String componentId, Trigger trigger, int i, final C2243471Ckg config, final IDynamicPopViewHandler iDynamicPopViewHandler) {
        AbstractC856610XcG lynxDynamicPopViewTask;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = componentId;
        this.LIZIZ = trigger;
        this.LIZJ = i;
        String strLIZ = PopViewTriggerIdentifyKt.LIZ(trigger);
        strLIZ = strLIZ == null ? "" : strLIZ;
        String strLIZ2 = config.LIZ();
        this.LIZLLL = C11HM.LIZ(strLIZ, strLIZ2 != null ? strLIZ2 : "");
        C2243311CkQ c2243311CkQLIZJ = config.LIZJ();
        if (c2243311CkQLIZJ != null && c2243311CkQLIZJ.LJIILIIL()) {
            lynxDynamicPopViewTask = new AbstractC2243321CkR(config, this, iDynamicPopViewHandler) { // from class: X.1Cki
                public final C2243471Ckg e;
                public final IDynamicPopViewHandler f;

                @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                public final boolean canShowWithOtherTriggerPop() {
                    return false;
                }

                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Map<String, String> mapEmptyMap;
                    Map<String, String> mapEmptyMap2;
                    Intrinsics.checkNotNullParameter(context, "context");
                    FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                    if (fragmentActivityLIZJ == null) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity instanceof FragmentActivity) {
                            fragmentActivityLIZJ = (FragmentActivity) currentActivity;
                        } else {
                            fragmentActivityLIZJ = null;
                        }
                    }
                    boolean zLLILIL = false;
                    if (fragmentActivityLIZJ == null) {
                        return false;
                    }
                    if (!C1140930fge.LIZIZ(fragmentActivityLIZJ)) {
                        IDynamicPopViewHandler iDynamicPopViewHandler2 = this.f;
                        if (iDynamicPopViewHandler2 != null) {
                            zLLILIL = iDynamicPopViewHandler2.LLILIL(new C2243481Ckh(context, this.e, null));
                            if (zLLILIL) {
                            }
                        } else {
                            zLLILIL = true;
                        }
                        LifecycleOwner lifecycleOwner = context.LIZIZ;
                        String str = this.c.LIZ;
                        IDynamicPopViewHandler iDynamicPopViewHandler3 = this.d;
                        if (iDynamicPopViewHandler3 == null || (mapEmptyMap = iDynamicPopViewHandler3.LLIIZ()) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        PizzaPopViewComponentData.Companion.LIZ(lifecycleOwner, str, mapEmptyMap);
                        LifecycleOwner lifecycleOwner2 = context.LIZIZ;
                        String str2 = this.c.LIZ;
                        IDynamicPopViewHandler iDynamicPopViewHandler4 = this.d;
                        if (iDynamicPopViewHandler4 == null || (mapEmptyMap2 = iDynamicPopViewHandler4.getExtraMobParams()) == null) {
                            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                        }
                        PizzaPopViewComponentData.Companion.LIZIZ(lifecycleOwner2, str2, mapEmptyMap2);
                    }
                    return zLLILIL;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(config, "config");
                    Intrinsics.checkNotNullParameter(this, "registry");
                    String str = this.LIZLLL;
                    String str2 = this.LIZ;
                    String strLIZ3 = PopViewTriggerIdentifyKt.LIZ(this.LIZIZ);
                    super(config, new C2243451Cke(str, str2, strLIZ3 == null ? this.LIZIZ.getTag() : strLIZ3, this.LIZJ), iDynamicPopViewHandler);
                    this.e = config;
                    this.f = iDynamicPopViewHandler;
                }
            };
        } else {
            lynxDynamicPopViewTask = new LynxDynamicPopViewTask(config, this, iDynamicPopViewHandler);
        }
        this.LJ = lynxDynamicPopViewTask;
    }
}
