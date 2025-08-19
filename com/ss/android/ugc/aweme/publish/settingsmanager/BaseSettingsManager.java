package com.ss.android.ugc.aweme.publish.settingsmanager;

import X.C2268221DjV;
import X.C747000TBv;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes11.dex */
public abstract class BaseSettingsManager {
    public final PublishData LIZ;
    public final PageApi LIZIZ;
    public final ObjectContainer LIZJ;
    public final C747000TBv LIZLLL;
    public final User LJ;
    public final Lazy LJFF;

    public abstract List<BasePublishSettingItem<?>> LIZIZ(PublishData publishData, PageApi pageApi);

    public final List<BasePublishSettingItem<?>> LIZJ() {
        return (List) this.LJFF.getValue();
    }

    public final void LIZ() {
        C747000TBv c747000TBv = this.LIZLLL;
        List<BasePublishSettingItem<?>> settings = LIZJ();
        c747000TBv.getClass();
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (c747000TBv) {
            c747000TBv.LIZ = true;
            c747000TBv.LIZIZ = settings;
        }
    }

    public final List<BasePublishSettingItem<?>> LIZLLL(DisplayPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(LIZJ()), new ALambdaS902S0100000_18(position, 78)));
    }

    public BaseSettingsManager(PublishData publishData, PageApi pageApi, ObjectContainer objectContainer) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(pageApi, "pageApi");
        this.LIZ = publishData;
        this.LIZIZ = pageApi;
        this.LIZJ = objectContainer;
        this.LIZLLL = new C747000TBv();
        this.LJ = C2268221DjV.LIZ().getAccountService().getCurUser();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 32));
    }
}
