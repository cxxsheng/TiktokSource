package com.ss.android.ugc.aweme.school.campus2023.popview;

import X.AbstractC19824012aZ;
import X.C112J;
import X.C11FZ;
import X.C549160LYx;
import X.C788130Up6;
import X.InterfaceC20236113zw;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CampusFuncCardDialogTask extends AbstractC19824012aZ<CampusFuncCardDialog> {
    public final Scene e;
    public String f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene CAMPUS_CERTIFICATION;
        public static final Scene ENTER_CAMPUS_DETAIL_PAGE;
        public static final Scene PUBLICATION_COMPLETED_LANDING_FAMILIAR_OR_FOLLOW_TAB;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("CAMPUS_CERTIFICATION", 0);
            CAMPUS_CERTIFICATION = scene;
            Scene scene2 = new Scene("ENTER_CAMPUS_DETAIL_PAGE", 1);
            ENTER_CAMPUS_DETAIL_PAGE = scene2;
            Scene scene3 = new Scene("PUBLICATION_COMPLETED_LANDING_FAMILIAR_OR_FOLLOW_TAB", 2);
            PUBLICATION_COMPLETED_LANDING_FAMILIAR_OR_FOLLOW_TAB = scene3;
            Scene[] sceneArr = {scene, scene2, scene3};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i) {
        }
    }

    public CampusFuncCardDialogTask(Scene dialogScene) {
        Intrinsics.checkNotNullParameter(dialogScene, "dialogScene");
        this.e = dialogScene;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJFF(this.e, context.LIZJ());
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
            CampusFuncCardDialog campusFuncCardDialog = new CampusFuncCardDialog();
            campusFuncCardDialog.showNow(supportFragmentManager, "CampusFuncCardDialogTask");
            return campusFuncCardDialog;
        }
        return null;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C11FZ.LIZ[this.e.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                CampusGuideDialogHelper campusGuideDialogHelper = CampusGuideDialogHelper.LIZ;
                ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 718);
                ALambdaS869S0100000_38 aLambdaS869S0100000_382 = new ALambdaS869S0100000_38(this, 719);
                campusGuideDialogHelper.getClass();
                CampusGuideDialogHelper.LIZ(aLambdaS869S0100000_38, aLambdaS869S0100000_382);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C549160LYx.LIZ(this, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    @Override // X.InterfaceC1022400cbT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShowBySync(X.C112J r7) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.school.api.SchoolService r0 = com.ss.android.ugc.aweme.school.api.SchoolService.INSTANCE
            X.10g1 r0 = r0.LIZLLL()
            boolean r0 = r0.LJ()
            r5 = 0
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialogTask$Scene r4 = r6.e
            androidx.fragment.app.FragmentActivity r3 = r7.LIZJ()
            r2 = 1
            if (r3 == 0) goto L5c
            com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialogTask$Scene r1 = r6.e
            com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialogTask$Scene r0 = com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialogTask.Scene.PUBLICATION_COMPLETED_LANDING_FAMILIAR_OR_FOLLOW_TAB
            if (r1 != r0) goto L66
            com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper r0 = com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LIZLLL
            com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LIZLLL = r5
            if (r0 == 0) goto L66
            java.lang.String r1 = com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LIZJ
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LIZJ = r0
        L32:
            r6.f = r1
            boolean r0 = r6.LJFF(r4, r3)
            if (r0 == 0) goto L5c
            int[] r1 = X.C11FZ.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L5b
            r0 = 2
            if (r1 == r0) goto L5d
            r0 = 3
            if (r1 != r0) goto L68
            com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper r2 = com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LIZ
            r2.getClass()
            X.11Ff r1 = com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LJ
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper.LIZIZ
            r0 = r0[r5]
            boolean r0 = r1.LIZ(r2, r0)
            if (r0 != 0) goto L5c
        L5b:
            r5 = 1
        L5c:
            return r5
        L5d:
            java.lang.String r0 = r6.f
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L5c
            goto L5b
        L66:
            r1 = 0
            goto L32
        L68:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialogTask.canShowBySync(X.112J):boolean");
    }

    public final boolean LJFF(Scene scene, FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return false;
        }
        int i = C11FZ.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                String str = this.f;
                if (Intrinsics.areEqual(str, "FAMILIAR")) {
                    return FamiliarTabService.INSTANCE.baseService().LLIIL(fragmentActivity);
                }
                if (!Intrinsics.areEqual(str, "FOLLOW")) {
                    return false;
                }
                C788130Up6.LIZ.getClass();
                InterfaceC20236113zw interfaceC20236113zw = (InterfaceC20236113zw) C788130Up6.LJFF(InterfaceC20236113zw.class, fragmentActivity);
                if (interfaceC20236113zw == null) {
                    return false;
                }
                return interfaceC20236113zw.x5(fragmentActivity);
            }
        }
        return true;
    }
}
