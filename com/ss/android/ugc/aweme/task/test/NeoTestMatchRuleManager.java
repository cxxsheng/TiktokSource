package com.ss.android.ugc.aweme.task.test;

import X.C1039703vE;
import X.InterfaceC1102140eg5;
import X.InterfaceC1102410egW;
import X.InterfaceC1106670enO;
import X.InterfaceC1106700enR;
import android.app.Activity;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class NeoTestMatchRuleManager implements InterfaceC1102140eg5 {
    @Override // X.InterfaceC1102140eg5
    public boolean onFinishClick(String str) {
        return false;
    }

    @Override // X.InterfaceC1102140eg5
    public void unbind() {
    }

    @Override // X.InterfaceC1102140eg5
    public void bindRule(InterfaceC1102410egW task, final Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106670enO)) {
            obj = null;
        }
        InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) obj;
        if (interfaceC1106670enO != null) {
            interfaceC1106670enO.LIZ(ProcessLifecycleOwner.Companion.get(), new InterfaceC1106700enR() { // from class: X.0Jfl
                @Override // X.InterfaceC1106700enR
                public final void LIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void LIZLLL(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void onPause(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void onResume(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (!(activity instanceof AnonymousClass1463)) {
                        String localClassName = activity.getLocalClassName();
                        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "LandscapeFeedActivity", false, 2, (Object) null)) {
                            onRuleChange.invoke(Boolean.TRUE);
                            return;
                        }
                    }
                    onRuleChange.invoke(Boolean.FALSE);
                }
            }, null);
        }
    }
}
