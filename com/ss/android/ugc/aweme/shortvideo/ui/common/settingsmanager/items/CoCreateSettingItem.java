package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TB8;
import X.C0TDI;
import X.C745270T5e;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.CoCreateSettingItem;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoCreateSettingItem extends BasePublishSettingItem<Object> implements C0TA2 {
    public final Lazy LJIIJJI;
    public CoCreateModuleNew LJIIL;
    public final C0TA9 LJIILIIL;
    public final CoCreateSettingItem LJIILJJIL;
    public final C745270T5e LJIILL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0T5e] */
    public CoCreateSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 263));
        this.LJIILIIL = new C0TA9(PublishSettingName.CO_CREATE, new C0TB8() { // from class: X.0TBS
            {
                SettingGroup settingGroup = SettingGroup.DEFAULT;
            }
        });
        this.LJIILJJIL = this;
        this.LJIILL = new SettingUseDataMonitor() { // from class: X.0T5e
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                boolean z;
                List<CoCreatorModel> coCreatorModel = this.LIZLLL.LIZ.getPublishModel().getCoCreatorModel();
                if (coCreatorModel != null && !coCreatorModel.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                return !z;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean z;
                List<CoCreatorModel> coCreatorModel = this.LIZLLL.LIZ.getPublishModel().getCoCreatorModel();
                if (coCreatorModel != null && !coCreatorModel.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                return TuplesKt.to(Boolean.valueOf(!z), null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(final LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        LJJIFFI();
        if (EditorPerfOptSwitch.LIZ().getPublishCoCreateOpt()) {
            pageLifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0TBk
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    CoCreateSettingItem coCreateSettingItem = this.a;
                    if (coCreateSettingItem.LJIIL == null) {
                        coCreateSettingItem.LJJIII(pageLifecycleOwner);
                    }
                }
            });
        } else {
            LJJIII(pageLifecycleOwner);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(androidx.lifecycle.LifecycleOwner r18) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.CoCreateSettingItem.LJJIII(androidx.lifecycle.LifecycleOwner):void");
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        return (View) this.LJIIJJI.getValue();
    }
}
