package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.C19348710g6;
import X.C2262741Daf;
import X.C2262931Day;
import X.C551550LdO;
import X.InterfaceC1477705jg;
import X.InterfaceC2262811Dam;
import X.InterfaceC2263541Dbx;
import android.os.Bundle;
import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.detail.others.OthersDetailReplace;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.detail.personal.ProfileDetailReplace;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import java.util.List;
import kotlin.jvm.internal.ALambdaS26S0500000_13;

/* loaded from: classes44.dex */
public final class PostTabListClickComponent extends AbsPostTabComponent implements InterfaceC1477705jg, InterfaceC2263541Dbx {
    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabListClickComponent";
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC2263541Dbx
    public final InterfaceC1477705jg tT0() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x0421, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual("personal_center", r3 != null ? r3.LJIIZILJ : null) != false) goto L220;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x06e2 A[Catch: JSONException -> 0x075a, TryCatch #0 {JSONException -> 0x075a, blocks: (B:394:0x06c7, B:397:0x06cd, B:399:0x06d5, B:401:0x06dc, B:404:0x06eb, B:406:0x06f3, B:408:0x06f9, B:409:0x0702, B:411:0x0710, B:412:0x0714, B:414:0x071a, B:416:0x0728, B:423:0x073d, B:424:0x0741, B:426:0x0747, B:419:0x0735, B:427:0x074b, B:429:0x0753, B:430:0x0756, B:402:0x06e2), top: B:554:0x06c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0710 A[Catch: JSONException -> 0x075a, TryCatch #0 {JSONException -> 0x075a, blocks: (B:394:0x06c7, B:397:0x06cd, B:399:0x06d5, B:401:0x06dc, B:404:0x06eb, B:406:0x06f3, B:408:0x06f9, B:409:0x0702, B:411:0x0710, B:412:0x0714, B:414:0x071a, B:416:0x0728, B:423:0x073d, B:424:0x0741, B:426:0x0747, B:419:0x0735, B:427:0x074b, B:429:0x0753, B:430:0x0756, B:402:0x06e2), top: B:554:0x06c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0753 A[Catch: JSONException -> 0x075a, TryCatch #0 {JSONException -> 0x075a, blocks: (B:394:0x06c7, B:397:0x06cd, B:399:0x06d5, B:401:0x06dc, B:404:0x06eb, B:406:0x06f3, B:408:0x06f9, B:409:0x0702, B:411:0x0710, B:412:0x0714, B:414:0x071a, B:416:0x0728, B:423:0x073d, B:424:0x0741, B:426:0x0747, B:419:0x0735, B:427:0x074b, B:429:0x0753, B:430:0x0756, B:402:0x06e2), top: B:554:0x06c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x097a  */
    /* JADX WARN: Type inference failed for: r3v161, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1477705jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r28, com.ss.android.ugc.aweme.feed.model.Aweme r29, java.lang.String r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListClickComponent.onClick(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public final User LJJII() {
        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
        if (c2262741DafLJJIFFI != null) {
            return c2262741DafLJJIFFI.LIZ;
        }
        return null;
    }

    public final String LJJIII() {
        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
        if (c2262741DafLJJIFFI != null) {
            return c2262741DafLJJIFFI.LIZIZ;
        }
        return null;
    }

    public final C19348710g6 LJJIIJ() {
        C2262931Day c2262931DayLJIIL = LJIIL();
        if (c2262931DayLJIIL != null) {
            return c2262931DayLJIIL.LIZ;
        }
        return null;
    }

    public static boolean LJJIIJZLJL(boolean z) {
        if (z) {
            if (((Boolean) ProfileDetailReplace.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        if (((Boolean) OthersDetailReplace.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1477705jg
    public final void onClickDiggItem(View view, Aweme aweme, int i) {
        InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
        if (interfaceC2262811DamQK0 != null) {
            interfaceC2262811DamQK0.hx(i, aweme);
        }
    }

    public static void LJJIIZI(boolean z, List list, Aweme aweme, SmartImageView smartImageView, ProfileDetailParam profileDetailParam, Bundle bundle) {
        String str;
        DetailFeedScene detailFeedScene;
        ALambdaS26S0500000_13 aLambdaS26S0500000_13 = new ALambdaS26S0500000_13(list, (List<? extends Aweme>) smartImageView, (View) aweme, (Aweme) profileDetailParam, (ProfileDetailParam) bundle, (Bundle) 2);
        if (z) {
            str = "from_profile_self";
            detailFeedScene = DetailFeedScene.PERSONAL_HOMEPAGE;
        } else {
            str = "from_profile_other";
            detailFeedScene = DetailFeedScene.OTHERS_HOMEPAGE;
        }
        C551550LdO.LIZ(detailFeedScene, str, aLambdaS26S0500000_13);
    }
}
