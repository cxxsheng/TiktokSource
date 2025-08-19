package com.ss.android.ugc.aweme.shortvideo.edit;

import com.ss.android.ugc.aweme.davinci.AdvancedEditorViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class VEVideoPublishEditActivityKoltinAdapterKt$bindComponents$3$1$1$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    public VEVideoPublishEditActivityKoltinAdapterKt$bindComponents$3$1$1$3(Object obj) {
        super(0, obj, VEVideoPublishEditActivity.class, "isSupportMemoryOpt", "isSupportMemoryOpt()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) this.receiver;
        vEVideoPublishEditActivity.getClass();
        boolean zIsShowState = AdvancedEditorViewModel.get(vEVideoPublishEditActivity).isShowState();
        ArrayList<String> arrayList = AICoverManager.LIZ;
        boolean z = true;
        if (AICoverManager.LIZLLL == AICoverManager.State.EXTRACT) {
            z = false;
        } else if (!zIsShowState) {
            z = vEVideoPublishEditActivity.H;
        }
        return Boolean.valueOf(z);
    }
}
