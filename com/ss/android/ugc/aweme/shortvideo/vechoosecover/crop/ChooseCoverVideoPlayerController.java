package com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop;

import X.AbstractActivityC765790TuA;
import X.C02XT;
import X.C0S1E;
import X.C0S1H;
import X.C0S1J;
import X.C0S45;
import X.C0S46;
import X.C0S4B;
import X.C713310Rri;
import X.C715160Ruh;
import X.C715290Ruu;
import X.C720370S7k;
import X.C908020Zcz;
import X.InterfaceC765860TuH;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.vesdk.VEEditor;
import dmt.av.video.VEPreviewParams;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ChooseCoverVideoPlayerController implements InterfaceC765860TuH {
    public final InitFrom LIZ;
    public C0S1E LIZIZ;
    public VEPreviewParams LIZJ;
    public LifecycleOwner LIZLLL;
    public VideoPublishEditModel LJ;
    public final MutableLiveData<C715290Ruu> LJFF;
    public final C0S1J<C715160Ruh> LJI;
    public final C908020Zcz<C713310Rri> LJII;
    public final MutableLiveData<Bitmap> LJIIIIZZ;
    public final MutableLiveData<Boolean> LJIIIZ;
    public Function0<Unit> LJIIJ;

    @Override // X.InterfaceC765860TuH
    public final void LIZIZ(AbstractActivityC765790TuA context, AbstractActivityC765790TuA owner, CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
    }

    @Override // X.InterfaceC765860TuH
    public final MutableLiveData<Boolean> LIZJ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC765860TuH
    public final MutableLiveData<Bitmap> LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public /* synthetic */ ChooseCoverVideoPlayerController() {
        this(InitFrom.COVER_CHOOSE);
    }

    @Override // X.InterfaceC765860TuH
    public final C0S1E LIZ() {
        return LJIIIZ();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InitFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InitFrom[] $VALUES;
        public static final InitFrom COVER_CHOOSE;
        public static final InitFrom COVER_GENERATOR;

        public static EnumEntries<InitFrom> getEntries() {
            return $ENTRIES;
        }

        public static InitFrom[] values() {
            return (InitFrom[]) $VALUES.clone();
        }

        static {
            InitFrom initFrom = new InitFrom("COVER_GENERATOR", 0);
            COVER_GENERATOR = initFrom;
            InitFrom initFrom2 = new InitFrom("COVER_CHOOSE", 1);
            COVER_CHOOSE = initFrom2;
            InitFrom[] initFromArr = {initFrom, initFrom2};
            $VALUES = initFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(initFromArr);
        }

        public static InitFrom valueOf(String str) {
            return (InitFrom) Enum.valueOf(InitFrom.class, str);
        }

        public InitFrom(String str, int i) {
        }
    }

    @Override // X.InterfaceC765860TuH
    public final void LJII() {
        this.LJFF.setValue(C715290Ruu.LIZJ());
    }

    public final C0S1E LJIIIZ() {
        C0S1E c0s1e = this.LIZIZ;
        if (c0s1e != null) {
            return c0s1e;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // X.InterfaceC765860TuH
    public final boolean LJFF() {
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("is_low_memory_machine_for_tools", false);
        VideoPublishEditModel videoPublishEditModel = this.LJ;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel = null;
        }
        if (!videoPublishEditModel.isMvThemeVideoType() && !booleanValue) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC765860TuH
    public final void LIZLLL(float f) {
        this.LJFF.setValue(C715290Ruu.LIZLLL((long) (LJIIIZ().LJIJJ.getDuration() * f)));
    }

    public ChooseCoverVideoPlayerController(InitFrom initFrom) {
        Intrinsics.checkNotNullParameter(initFrom, "initFrom");
        this.LIZ = initFrom;
        this.LJFF = new MutableLiveData<>();
        this.LJI = new C0S1J<>();
        this.LJII = new C908020Zcz<>();
        this.LJIIIIZZ = new MutableLiveData<>();
        this.LJIIIZ = new MutableLiveData<>();
    }

    @Override // X.InterfaceC765860TuH
    public final C02XT LJI(int i) {
        C0S1H mVEEditor = LJIIIZ().LJIJJ;
        Intrinsics.checkNotNullExpressionValue(mVEEditor, "mVEEditor");
        int duration = mVEEditor.getDuration();
        if (LJFF()) {
            return new C0S45();
        }
        VideoPublishEditModel videoPublishEditModel = this.LJ;
        VEEditor.GET_FRAMES_FLAGS get_frames_flags = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel = null;
        }
        if (videoPublishEditModel.isMultiVideoEdit()) {
            C0S1H mVEEditor2 = LJIIIZ().LJIJJ;
            Intrinsics.checkNotNullExpressionValue(mVEEditor2, "mVEEditor");
            LifecycleOwner lifecycleOwner = this.LIZLLL;
            if (lifecycleOwner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("owner");
                lifecycleOwner = null;
            }
            if (C720370S7k.LIZ()) {
                get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
            }
            return new C0S46(mVEEditor2, lifecycleOwner, i, duration, 0, get_frames_flags);
        }
        C0S1H mVEEditor3 = LJIIIZ().LJIJJ;
        Intrinsics.checkNotNullExpressionValue(mVEEditor3, "mVEEditor");
        LifecycleOwner lifecycleOwner2 = this.LIZLLL;
        if (lifecycleOwner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            lifecycleOwner2 = null;
        }
        if (C720370S7k.LIZ()) {
            get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
        }
        return new C0S4B(mVEEditor3, lifecycleOwner2, i, get_frames_flags, "choose_cover");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0149  */
    @Override // X.InterfaceC765860TuH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.content.Context r22, androidx.lifecycle.LifecycleOwner r23, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r24) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController.LJ(android.content.Context, androidx.lifecycle.LifecycleOwner, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }
}
