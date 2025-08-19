package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0GHI;
import X.C0TEP;
import X.C1G59;
import X.C20786516Fo;
import X.C2317371Fga;
import X.C746420T9p;
import X.C749650TMa;
import X.InterfaceC746200T8t;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImShortCutPublishEntrance extends ShortCutPublishEntrance {
    public final String LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance, com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public final void toMainActivity() {
        ((C20786516Fo) C2317371Fga.LIZJ).LJIIIZ(getContext(), getModel().mStickerID);
        RuntimeBehaviorManager.LIZIZ();
        PublishMob.LJIJJ(getModel());
        PublishMob.LJJ(getModel());
        C749650TMa c749650TMa = C749650TMa.LIZ;
        RealStartPublishServiceFrom realStartPublishServiceFrom = RealStartPublishServiceFrom.OUTER;
        InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(getModel());
        boolean z = false;
        interfaceC746200T8tLIZ.LIZJ(this.LJ, this.LJI, this.LIZLLL, false, false);
        MicroAppModel microAppModel = getModel().microAppModel;
        int i = this.LJFF;
        AVMusic aVMusic = getModel().miniAppShareBgm;
        int i2 = getModel().miniAppShareBgmStatusCode;
        EditGameModel editGameModel = getModel().getEditGameModel();
        Intrinsics.checkNotNullExpressionValue(editGameModel, "getEditGameModel(...)");
        interfaceC746200T8tLIZ.LIZLLL(microAppModel, i, aVMusic, i2, editGameModel);
        interfaceC746200T8tLIZ.LIZIZ("extra_enter_from_im", true);
        Bundle bundleBuild = interfaceC746200T8tLIZ.build();
        AwemeDraft draft = getDraft();
        c749650TMa.getClass();
        Intent intent = new Intent();
        intent.putExtra("publish_bundle", bundleBuild);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishServiceImpl_startImVideoPublish_");
        sb.append(realStartPublishServiceFrom.name());
        intent.putExtra("route_cid", StringBuilderCache.release(sb));
        String strAddPublishTask = PublishScheduler.addPublishTask(realStartPublishServiceFrom, bundleBuild, draft);
        PublishScheduler.startCacheTask(true);
        if (strAddPublishTask == null) {
            C1G59.LJI(C0GHI.LIZIZ, "Already In publish, can not start new");
        } else {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(strAddPublishTask);
            intent.putStringArrayListExtra("multi_publish_id", arrayList);
            EventBusWrapper.post(new C746420T9p(intent));
            z = true;
        }
        C749650TMa.LJIIIZ(bundleBuild, null, z);
        if (getModel().isSaveLocal()) {
            CreativeMonitorExperiment.LJII("download", new ALambdaS901S0100000_17(this, 165));
        }
        if (Intrinsics.areEqual("message_button", getModel().imEntrance)) {
            CreativeMonitorExperiment.LJII("publish", new ALambdaS491S0200000_18(this, new C0TEP(getModel(), null).LIZ(), 52));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImShortCutPublishEntrance(FragmentActivity context, Bundle inputBundle, VideoPublishEditModel model, String str) {
        super(context, inputBundle, model, RealStartPublishServiceFrom.OUTER, true, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJIILLIIL = str;
    }
}
