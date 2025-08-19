package com.ss.android.ugc.aweme.poi.anchor.task.publish;

import X.C20834816Yd;
import X.C510810Jts;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.android.ugc.aweme.services.publish.GroupPublishModel;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PoiTaskPublishModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GroupExtensionStateModel extends GroupPublishModel implements LifecycleOwner {
    public static final ExtensionState g = ExtensionState.Companion.getEmpty();
    public ExtensionDataRepo a;
    public IGroupPublishExtension b;
    public ExtensionState c;
    public final C20834816Yd d;
    public GroupPublishModel.OnExtensionStateChangedListener e;
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.services.publish.GroupPublishModel
    public final int getIcon() {
        return R.drawable.__res_0x7f082a3a;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.GroupPublishModel
    public final int getSubTitle() {
        return R.string.__res_0x7f1169af;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.GroupPublishModel
    public final int getTitle() {
        return R.string.__res_0x7f1169ad;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.GroupPublishModel
    public final void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (Lifecycle) this.f.getValue();
    }

    public GroupExtensionStateModel() {
        ExtensionState extensionState = g;
        this.c = extensionState.copy(PoiTaskPublishModel.class, extensionState.isAvailable, extensionState.isSelected, extensionState.isEnable);
        this.d = new C20834816Yd(this);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 456));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.GroupPublishModel
    public final void setStateChangedListener(GroupPublishModel.OnExtensionStateChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.GroupPublishModel
    public final void onCreate(IGroupPublishExtension extension, ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        this.b = extension;
        ExtensionDataRepo extensionDataRepo = extensionMisc.getExtensionDataRepo();
        this.a = extensionDataRepo;
        if (extensionDataRepo != null) {
            extensionDataRepo.getStarAtlasState().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 391)));
            extensionDataRepo.getStarAtlasExtension().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 392)));
            extensionDataRepo.getWithStarAtlasMission().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 393)));
            extensionDataRepo.getWithStarAtlasAnchor().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 394)));
            extensionDataRepo.getWithStarAtlasOrderGoods().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 395)));
            extensionDataRepo.getWithStarAtlasOrderLink().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 396)));
            extensionDataRepo.getWithStarAtlasOrderPoi().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 397)));
        }
        ExtensionDataRepo extensionDataRepo2 = this.a;
        if (extensionDataRepo2 != null) {
            extensionDataRepo2.getPoiTaskState().observe(this, new C510810Jts(new ALambdaS926S0100000_42(this, 390)));
        }
    }
}
