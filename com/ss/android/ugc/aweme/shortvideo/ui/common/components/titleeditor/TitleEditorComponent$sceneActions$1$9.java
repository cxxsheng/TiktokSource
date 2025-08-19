package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.C0T4D;
import X.C1FTD;
import X.C2317371Fga;
import X.InterfaceC746870TBi;
import X.InterfaceC747030TBy;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function1<List<? extends TextExtraStruct>, Unit> {
    public TitleEditorComponent$sceneActions$1$9(Object obj) {
        super(1, obj, TitleEditorComponent.class, "onContentEditorExtraListGet", "onContentEditorExtraListGet(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends TextExtraStruct> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends TextExtraStruct> list) {
        DraftAndPublishApi draftAndPublishApi;
        Integer numValueOf;
        LiveData<Pair<PermissionWrapper, C1FTD>> liveDataLq0;
        Pair<PermissionWrapper, C1FTD> value;
        PermissionWrapper first;
        InterfaceC747030TBy interfaceC747030TBy;
        TitleEditorComponent titleEditorComponent = (TitleEditorComponent) this.receiver;
        titleEditorComponent.getClass();
        if (list != null) {
            boolean z = true;
            if (!C0T4D.LIZ() ? !((draftAndPublishApi = (DraftAndPublishApi) titleEditorComponent.e.getValue(titleEditorComponent, TitleEditorComponent.N[3])) == null || !draftAndPublishApi.isPublishing()) : !((interfaceC747030TBy = (InterfaceC747030TBy) titleEditorComponent.l.getValue(titleEditorComponent, TitleEditorComponent.N[10])) == null || !interfaceC747030TBy.isPublishing())) {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                InterfaceC746870TBi interfaceC746870TBi = titleEditorComponent.f12612m;
                if (interfaceC746870TBi != null && (liveDataLq0 = interfaceC746870TBi.Lq0()) != null && (value = liveDataLq0.getValue()) != null && (first = value.getFirst()) != null) {
                    numValueOf = Integer.valueOf(first.getPermission());
                } else {
                    numValueOf = null;
                }
                if (!privacyPermissionService.LJJIII(numValueOf)) {
                    z = false;
                }
            }
            IHashTagService iHashTagService = C2317371Fga.LJIIIZ;
            Iterator<? extends TextExtraStruct> it = list.iterator();
            while (it.hasNext()) {
                iHashTagService.LIZ(it.next().getHashTagName(), z);
            }
        }
    }
}
