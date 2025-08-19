package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Import implements Slab, Serializable {
    public ArrayList<ImportModel> contents = new ArrayList<>();
    public boolean enableMusicSync;

    public final ArrayList<ImportModel> getContents() {
        return this.contents;
    }

    public final boolean getEnableMusicSync() {
        return this.enableMusicSync;
    }

    public final void setEnableMusicSync(boolean z) {
        this.enableMusicSync = z;
    }

    public final ImportModel image(Function1<? super ImportModel, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImportModel importModel = new ImportModel();
        importModel.setType(1);
        init.invoke(importModel);
        this.contents.add(importModel);
        return importModel;
    }

    public final ImportModel video(Function1<? super ImportModel, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImportModel importModel = new ImportModel();
        importModel.setType(0);
        init.invoke(importModel);
        this.contents.add(importModel);
        return importModel;
    }
}
