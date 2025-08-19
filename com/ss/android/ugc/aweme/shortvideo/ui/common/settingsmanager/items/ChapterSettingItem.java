package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TB1;
import X.C0TB8;
import X.C0TDE;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C512160Jw3;
import X.C746990TBu;
import X.C747570TEa;
import X.C747580TEb;
import X.C752070TVi;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterNonBlockExperiment;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterAsyncV2Experiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.extention.ChapterModelExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChapterSettingItem extends BasePublishButtonSettingItem<Object> implements C0TA2 {
    public final Lazy LJIILJJIL;
    public final C0TA9 LJIILL;
    public final ChapterSettingItem LJIILLIIL;
    public final C0TB1 LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        return new C0TEY(new C746990TBu(R.drawable.__res_0x7f082a1e), new C0TEZ(new C747570TEa(R.string.__res_0x7f118ca1), null, 6), LJJIJIIJI(((InfiniChapterEditData) this.LJIILJJIL.getValue()).getDraftChapter()), new C747570TEa(R.string.__res_0x7f118ca1));
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        this.LIZIZ.LIZ(RequestToken.VIDEO_CHAPTER, new C0TDE() { // from class: X.0TB6
            /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
            @Override // X.C0TDE
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r6, android.content.Intent r7) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ChapterSettingItem r4 = r5.LIZ
                    if (r7 != 0) goto L8
                    r4.getClass()
                L7:
                    return
                L8:
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r4.LIZ
                    com.ss.ugc.aweme.creative.PublishModel r1 = r0.getPublishModel()
                    java.lang.String r0 = "chapter_recommend_source"
                    r2 = -1
                    int r0 = r7.getIntExtra(r0, r2)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r1.setChapterRecommendSource(r0)
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r4.LIZ
                    com.ss.ugc.aweme.creative.PublishModel r1 = r0.getPublishModel()
                    java.lang.String r0 = "recommend_chapter_apply_status"
                    int r0 = r7.getIntExtra(r0, r2)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r1.setRecommendChapterApplyStatus(r0)
                    if (r6 != r2) goto L7
                    boolean r0 = com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterNonBlockExperiment.LIZJ()
                    if (r0 == 0) goto L53
                    androidx.lifecycle.MutableLiveData<java.lang.String> r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJJIJ
                    java.lang.Object r1 = r0.getValue()
                    java.lang.String r0 = "generating"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L53
                    com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r4.LIZIZ
                    androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
                    r1 = 2131849667(0x7f1171c3, float:1.9332874E38)
                    com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH
                    com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LJ(r2, r1, r0)
                L53:
                    java.lang.String r1 = "edit_model"
                    boolean r0 = r7.hasExtra(r1)
                    r3 = 0
                    if (r0 == 0) goto L7c
                    android.os.Parcelable r0 = r7.getParcelableExtra(r1)
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r0
                    if (r0 == 0) goto L97
                    com.ss.ugc.aweme.creative.Chapter r1 = r0.getDraftChapter()
                L68:
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r4.LIZ
                    com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
                    r0.setChapter(r1)
                    X.0TEZ r2 = r4.LJJIJIIJI(r1)
                    r1 = 0
                    r0 = 27
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem.LJJIIJ(r4, r2, r3, r1, r0)
                    return
                L7c:
                    java.lang.String r1 = "edit_creation_model"
                    boolean r0 = r7.hasExtra(r1)
                    if (r0 == 0) goto L97
                    android.os.Parcelable r0 = r7.getParcelableExtra(r1)
                    com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = (com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext) r0
                    if (r0 == 0) goto L97
                    com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
                    if (r0 == 0) goto L97
                    com.ss.ugc.aweme.creative.Chapter r1 = r0.getChapter()
                    goto L68
                L97:
                    r1 = r3
                    goto L68
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0TB6.LIZ(int, android.content.Intent):void");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0TB1] */
    public ChapterSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 262));
        this.LJIILL = new C0TA9(PublishSettingName.CHAPTER, new C0TB8() { // from class: X.0TB7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
            {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 3;
                }
                ((Number) callScope.getCallResult().value).intValue();
                SettingGroup settingGroup = SettingGroup.AREA_1;
            }
        });
        this.LJIILLIIL = this;
        this.LJIIZILJ = new SettingUseDataMonitor() { // from class: X.0TB1
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                Chapter chapter = this.LIZLLL.LIZ.getPublishModel().getChapter();
                if (chapter != null && ChapterModelExtKt.isNotEmptyChapter(chapter)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LIZ() {
                /*
                    r2 = this;
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ChapterSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
                    com.ss.ugc.aweme.creative.Chapter r0 = r0.getChapter()
                    if (r0 == 0) goto L1f
                    boolean r1 = com.ss.ugc.aweme.extention.ChapterModelExtKt.isNotEmptyChapter(r0)
                    r0 = 1
                    if (r1 != r0) goto L1f
                L15:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    r0 = 0
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    return r0
                L1f:
                    r0 = 0
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0TB1.LIZ():kotlin.Pair");
            }
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJIIJIL(java.lang.String r3) {
        /*
            r2 = this;
            r1 = 2131856551(0x7f118ca7, float:1.9346837E38)
            if (r3 != 0) goto L6
            return r1
        L6:
            kotlin.Lazy r0 = r2.LJIILJJIL
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData r0 = (com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData) r0
            com.ss.ugc.aweme.creative.Chapter r0 = r0.getDraftChapter()
            boolean r0 = com.ss.ugc.aweme.extention.ChapterModelExtKt.isNotEmptyChapter(r0)
            if (r0 == 0) goto L1c
            r0 = 2131856549(0x7f118ca5, float:1.9346833E38)
            return r0
        L1c:
            int r0 = r3.hashCode()
            switch(r0) {
                case -1867169789: goto L30;
                case 305703154: goto L24;
                case 406851143: goto L45;
                case 1032701634: goto L3c;
                default: goto L23;
            }
        L23:
            return r1
        L24:
            java.lang.String r0 = "generating"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L23
            r1 = 2131849664(0x7f1171c0, float:1.9332868E38)
            return r1
        L30:
            java.lang.String r0 = "success"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L23
            r1 = 2131849666(0x7f1171c2, float:1.9332872E38)
            return r1
        L3c:
            java.lang.String r0 = "fail_not_support"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4e
            return r1
        L45:
            java.lang.String r0 = "fail_retry"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4e
            return r1
        L4e:
            r1 = 2131849665(0x7f1171c1, float:1.933287E38)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ChapterSettingItem.LJJIJIIJIL(java.lang.String):int");
    }

    public final C0TEZ LJJIJIIJI(Chapter chapter) {
        int iLJJIJIIJIL;
        if (chapter != null && ChapterModelExtKt.isNotEmptyChapter(chapter)) {
            if (SmartChapterAsyncV2Experiment.LIZ()) {
                String string = this.LIZIZ.getActivity().getString(R.string.__res_0x7f118ca5);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return new C0TEZ(new C747580TEb(string), null, 6);
            }
            String string2 = this.LIZIZ.getActivity().getString(R.string.__res_0x7f118ca6, Integer.valueOf(chapter.getChapterDetails().size()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return new C0TEZ(new C747580TEb(string2), null, 6);
        }
        if (SmartChapterAsyncV2Experiment.LIZ()) {
            if (SyncSmartChapterNonBlockExperiment.LIZIZ()) {
                iLJJIJIIJIL = R.string.__res_0x7f118ca7;
            } else {
                iLJJIJIIJIL = LJJIJIIJIL(GenerateSmartChapterWithFlowHelper.LJJIJ.getValue());
            }
            String string3 = this.LIZIZ.getActivity().getString(iLJJIJIIJIL);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return new C0TEZ(new C747580TEb(string3), null, 6);
        }
        return new C0TEZ(new C747580TEb(""), null, 6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r4.LIZ
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            com.ss.ugc.aweme.creative.Chapter r0 = r0.getChapter()
            if (r0 == 0) goto L47
            boolean r0 = com.ss.ugc.aweme.extention.ChapterModelExtKt.isNotEmptyChapter(r0)
            if (r0 == 0) goto L47
            java.lang.String r3 = "added"
        L19:
            kotlin.Lazy r0 = r4.LJIILJJIL
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData r2 = (com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData) r2
            int r1 = r6 + 1
            com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition r0 = com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition.PUBLISH_EXTEND_AREA
            if (r5 != r0) goto L44
            java.lang.String r0 = "post_page"
        L29:
            X.C752070TVi.LJIIIIZZ(r2, r0, r1, r3)
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r4.LIZIZ
            androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
            kotlin.Lazy r0 = r4.LJIILJJIL
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData r1 = (com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData) r1
            com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken r0 = com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken.VIDEO_CHAPTER
            int r0 = r0.getUniqueCode()
            X.C752070TVi.LJIIJJI(r2, r1, r0, r3)
            return
        L44:
            java.lang.String r0 = "advanced_settings"
            goto L29
        L47:
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJJIJ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L58
            int r0 = r1.hashCode()
            switch(r0) {
                case -1867169789: goto L5b;
                case 305703154: goto L66;
                case 406851143: goto L6f;
                case 1032701634: goto L78;
                default: goto L58;
            }
        L58:
            java.lang.String r3 = "edit"
            goto L19
        L5b:
            java.lang.String r0 = "success"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L58
            java.lang.String r3 = "succeed"
            goto L19
        L66:
            java.lang.String r3 = "generating"
            boolean r0 = r1.equals(r3)
            if (r0 != 0) goto L19
            goto L58
        L6f:
            java.lang.String r0 = "fail_retry"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L81
            goto L58
        L78:
            java.lang.String r0 = "fail_not_support"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L81
            goto L58
        L81:
            java.lang.String r3 = "fail"
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ChapterSettingItem.LJJIIZI(com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition, int):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem, com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        String str;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        InfiniChapterEditData infiniChapterEditData = (InfiniChapterEditData) this.LJIILJJIL.getValue();
        int i2 = i + 1;
        if (position == DisplayPosition.PUBLISH_EXTEND_AREA) {
            str = "post_page";
        } else {
            str = "advanced_settings";
        }
        C752070TVi.LJIIIZ(infiniChapterEditData, str, i2);
        if (SyncSmartChapterNonBlockExperiment.LIZJ()) {
            GenerateSmartChapterWithFlowHelper.LJJIJ.observe(containerLifecycleOwner, new C512160Jw3(new ALambdaS902S0100000_18(this, 344)));
        }
        return super.LJJI(containerLifecycleOwner, position, i);
    }
}
