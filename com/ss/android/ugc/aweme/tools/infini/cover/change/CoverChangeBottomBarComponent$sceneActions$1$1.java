package com.ss.android.ugc.aweme.tools.infini.cover.change;

import X.C680150QfK;
import X.C758380TiD;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverChangeBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverChangeBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, CoverChangeBottomBarComponent.class, "setCover", "setCover()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CoverChangeBottomBarComponent coverChangeBottomBarComponent = (CoverChangeBottomBarComponent) this.receiver;
        Activity activity = coverChangeBottomBarComponent.a.getActivity();
        if (activity != null) {
            C680150QfK c680150QfK = coverChangeBottomBarComponent.f;
            KProperty<?>[] kPropertyArr = CoverChangeBottomBarComponent.i;
            boolean z = true;
            InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) c680150QfK.getValue(coverChangeBottomBarComponent, kPropertyArr[1])).r5();
            int iIndexOf = ((InfiniWindowsPreviewApi) coverChangeBottomBarComponent.f.getValue(coverChangeBottomBarComponent, kPropertyArr[1])).Ae().LJJIJLIJ().indexOf(interfaceC741680SwNR5);
            if (InfiniPackDataReviewerExtKt.LJJLIIIJLLLLLLLZ(interfaceC741680SwNR5.getData()) != IMetadataCacheManager$MediaType.IMAGE) {
                C758380TiD.LIZ.LJ(activity, iIndexOf, true, new InfiniCoverEditData((CreationData) coverChangeBottomBarComponent.e.getValue(coverChangeBottomBarComponent, kPropertyArr[0]), 0), RequestToken.IMAGE_GROUP_CHANGE_COVER.getUniqueCode());
            } else {
                Intent intent = new Intent();
                intent.putExtra("KEY_IMAGE_COVER_CHANGE_PATH", CoverExtKt.LJIIIZ(interfaceC741680SwNR5.getData()));
                intent.putExtra("KEY_IMAGE_COVER_CHANGE_INDEX", iIndexOf);
                activity.setResult(-1, intent);
                activity.finish();
            }
            CreationData creationData = (CreationData) coverChangeBottomBarComponent.e.getValue(coverChangeBottomBarComponent, kPropertyArr[0]);
            if (CoverExtKt.LIZJ((CreationData) coverChangeBottomBarComponent.e.getValue(coverChangeBottomBarComponent, kPropertyArr[0])) == iIndexOf) {
                z = false;
            }
            CoverMobKt.LIZ(creationData, z);
        }
    }
}
