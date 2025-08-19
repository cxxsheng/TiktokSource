package com.ss.android.ugc.aweme.sticker.text2.edit.adveditor;

import X.C0T2M;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.SimplePager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTextStickerEditorComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function2<SimplePager.SelectPageFrom, C0T2M, Unit> {
    public ADVEditorTextStickerEditorComponent$sceneActions$1$3(Object obj) {
        super(2, obj, ADVEditorTextStickerEditorComponent.class, "onPagerSelected", "onPagerSelected(Lcom/ss/android/ugc/aweme/sticker/text2/edit/adveditor/SimplePager$SelectPageFrom;Lcom/ss/android/ugc/aweme/sticker/text2/edit/adveditor/SimplePager$Page;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(SimplePager.SelectPageFrom selectPageFrom, C0T2M c0t2m) {
        invoke2(selectPageFrom, c0t2m);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SimplePager.SelectPageFrom p0, C0T2M p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ADVEditorTextStickerEditorComponent aDVEditorTextStickerEditorComponent = (ADVEditorTextStickerEditorComponent) this.receiver;
        aDVEditorTextStickerEditorComponent.getClass();
        String str = p1.LIZ;
        int iHashCode = str.hashCode();
        boolean z = true;
        if (iHashCode != -1750846060) {
            if (iHashCode != -142566602) {
                if (iHashCode == 824937148 && str.equals("PAGE_TAG_KEYBOARD")) {
                    IEditDataDelegate iEditDataDelegateLIZLLL = aDVEditorTextStickerEditorComponent.s0().jy().LIZLLL();
                    if (p0 == SimplePager.SelectPageFrom.TAB_CLICK) {
                        z = false;
                    }
                    VideoEditPageMobHelper.LJIJ(z, iEditDataDelegateLIZLLL);
                    return;
                }
                return;
            }
            if (!str.equals("PAGE_TAG_FONT_STYLE")) {
                return;
            }
            VideoEditPageMobHelper.LJIJJLI(aDVEditorTextStickerEditorComponent.s0().jy().LIZLLL());
            return;
        }
        if (!str.equals("PAGE_TAG_TEXT_STYLE")) {
            return;
        }
        IEditDataDelegate iEditDataDelegateLIZLLL2 = aDVEditorTextStickerEditorComponent.s0().jy().LIZLLL();
        if (p0 == SimplePager.SelectPageFrom.TAB_CLICK) {
            z = false;
        }
        VideoEditPageMobHelper.LJIL(z, iEditDataDelegateLIZLLL2);
    }
}
