package com.ss.android.ugc.aweme.shortvideo.util.images;

import X.C0TAJ;
import X.C0TAK;
import X.C0TAL;
import X.C0TE1;
import X.C744930T3w;
import X.C746740TAv;
import android.content.Context;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import com.ss.android.ugc.aweme.shortvideo.util.AdvancedSettingsEntry;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImagesAdvanceSettingsManager implements IImagesAdvanceSettingsManager {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Context LIZ;
    public final FragmentManager LIZIZ;
    public BaseShortVideoContext LIZJ;
    public final AdvancedSettingsEntry LIZLLL;
    public PublishSettingPanel LJ;
    public final List<C746740TAv> LJFF;
    public final C0TAK LJI;
    public final C0TAL LJII;
    public C744930T3w LJIIIIZZ;
    public PublishDeclareModel LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:64:0x0232  */
    @Override // com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean init() {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.images.ImagesAdvanceSettingsManager.init():boolean");
    }

    public final String LIZ(int i) {
        String string = this.LIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager
    public final void showPanel(int i, PopupWindow.OnDismissListener onDismissListener) {
        boolean z;
        if (((ArrayList) this.LJFF).isEmpty()) {
            return;
        }
        C744930T3w c744930T3w = this.LJIIIIZZ;
        if (c744930T3w != null) {
            LightningMobKt.LIZIZ("click_advanced_settings", new ALambdaS902S0100000_18(c744930T3w, 402));
        }
        C0TE1 c0te1 = PublishSettingPanel.Companion;
        FragmentManager fragmentManager = this.LIZIZ;
        List<C746740TAv> list = this.LJFF;
        if (this.LIZLLL == AdvancedSettingsEntry.EditPage) {
            z = true;
        } else {
            z = false;
        }
        BaseShortVideoContext baseShortVideoContext = this.LIZJ;
        c0te1.getClass();
        this.LJ = C0TE1.LIZ(fragmentManager, list, "direct_click", z, i, baseShortVideoContext, onDismissListener);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0TAK] */
    public ImagesAdvanceSettingsManager(Context context, FragmentManager fragmentManager, BaseShortVideoContext shortVideoContext, AdvancedSettingsEntry createdBy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(createdBy, "createdBy");
        this.LIZ = context;
        this.LIZIZ = fragmentManager;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = createdBy;
        this.LJFF = new ArrayList();
        this.LJI = new C0TAJ() { // from class: X.0TAK
        };
        this.LJII = new C0TAL();
    }
}
