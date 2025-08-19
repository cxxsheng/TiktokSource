package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C0FF8;
import X.C0MZJ;
import X.C0MZL;
import X.C1702080uHj;
import X.C1732790v5G;
import X.C20456814uR;
import X.C568800MCl;
import X.C572880MSd;
import X.C575400Mal;
import X.C575940Mbd;
import X.C576000Mbj;
import X.C576010Mbk;
import X.C581660Mkr;
import X.InterfaceC558320LoJ;
import X.InterfaceC558570Loi;
import X.InterfaceC576170Mc0;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS23S1500000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class StoryMediaSireCell extends AbstractC576280McB {
    public static final /* synthetic */ int p = 0;
    public C0MZJ i;
    public C576010Mbk j;
    public ViewStub k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f10501m;
    public SimpleDraweeView n;
    public boolean o;

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        super.LJIILIIL();
        C575940Mbd.LIZJ(this.e, this.g);
    }

    @Override // X.AbstractC576280McB
    public void LJFF() throws Throwable {
        ViewStub viewStub;
        super.LJFF();
        View view = this.d;
        if (view != null) {
            this.i = new C0MZJ(view);
        }
        this.j = C576000Mbj.LIZ(this.f);
        View view2 = this.d;
        if (view2 != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pz2);
        } else {
            viewStub = null;
        }
        this.k = viewStub;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<java.lang.Integer, java.lang.Integer> LJIL(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r9) {
        /*
            r8 = this;
            java.lang.String r0 = "refMsgHint"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = r9.getRefMsgContent()
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIIIIZZ()
            if (r0 == 0) goto L63
            if (r2 == 0) goto L63
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
            r1 = 0
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent) r2
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent$MicroGameData r0 = r2.getMicroGameData()
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.getRealIconUrl()
            if (r0 == 0) goto L2a
            int r0 = r0.length()
            if (r0 != 0) goto L5c
        L2a:
            android.content.Context r0 = r8.f
            X.0MZH r7 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.CoverSizeHelper.LIZJ(r0, r1, r2)
        L30:
            if (r7 == 0) goto L5c
            kotlin.Pair r6 = new kotlin.Pair
            int r0 = r7.LIZ
            double r1 = (double) r0
            r4 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            double r1 = r1 * r4
            int r0 = (int) r1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r7.LIZIZ
            double r1 = (double) r0
            double r1 = r1 * r4
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.<init>(r3, r0)
            return r6
        L4f:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent
            if (r0 == 0) goto L5c
            android.content.Context r0 = r8.f
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent) r2
            X.0MZH r7 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.CoverSizeHelper.LIZLLL(r0, r1, r2)
            goto L30
        L5c:
            int r0 = X.C558920LpH.LIZ
            kotlin.Pair r6 = com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper.LJFF(r9)
            return r6
        L63:
            int r0 = X.C558920LpH.LIZ
            kotlin.Pair r6 = com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper.LJFF(r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell.LJIL(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint):kotlin.Pair");
    }

    @Override // X.AbstractC576280McB
    public void LIZ(final RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        final Message currentMsg;
        final String md5;
        C0MZL c0mzl;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            C1732790v5G.LIZ.getClass();
            if (!TextUtils.isEmpty(C1732790v5G.LJ(currentMsg))) {
                String strLJ = C1732790v5G.LJ(currentMsg);
                if (strLJ == null) {
                    strLJ = "";
                }
                refMsgHint.setContent(strLJ);
            }
            BaseContent baseContent = null;
            C0MZL c0mzlGenerateCoverUrlModelWrapper = refMsgHint.generateCoverUrlModelWrapper(currentMsg, null);
            if (c0mzlGenerateCoverUrlModelWrapper == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("urlModelWrap is null when StoryMediaSireCell updateRef");
                sb.append(" message->");
                sb.append(currentMsg);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            final Pair<Integer, Integer> pairLJIL = LJIL(refMsgHint);
            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
            if (!(refMsgContent instanceof BaseContent)) {
                refMsgContent = null;
            }
            EncryptUrlModel encryptUrlModelLIZIZ = C575940Mbd.LIZIZ(refMsgContent);
            final String strLIZ = C575940Mbd.LIZ(refMsgContent);
            if (encryptUrlModelLIZIZ != null) {
                md5 = encryptUrlModelLIZIZ.getMd5();
            } else {
                md5 = null;
            }
            C576010Mbk c576010Mbk = this.j;
            if (c576010Mbk == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storySireViewModel");
                c576010Mbk = null;
            }
            c576010Mbk.getClass();
            if (md5 != null && md5.length() != 0 && (c0mzl = (C0MZL) ((LinkedHashMap) c576010Mbk.a).get(md5)) != null) {
                LJIJJLI(c0mzl, strLIZ, pairLJIL, true);
                return;
            }
            LJIJJLI(c0mzlGenerateCoverUrlModelWrapper, strLIZ, pairLJIL, true);
            BaseContent refMsgContent2 = refMsgHint.getRefMsgContent();
            if (refMsgContent2 instanceof BaseContent) {
                baseContent = refMsgContent2;
            }
            EncryptUrlModel encryptUrlModelLIZIZ2 = C575940Mbd.LIZIZ(baseContent);
            if (encryptUrlModelLIZIZ2 == null) {
                return;
            }
            pairLJIL.getFirst().intValue();
            pairLJIL.getSecond().intValue();
            ClarityGear clarityGearLJI = LongPictureLoadUtil.LJI(refMsgContent);
            InterfaceC558570Loi c572880MSd = encryptUrlModelLIZIZ;
            if (encryptUrlModelLIZIZ == null) {
                c572880MSd = new C572880MSd();
            }
            encryptUrlModelLIZIZ2.fetchUrlList(C575400Mal.LIZIZ(clarityGearLJI, c572880MSd, "StoryMediaSireCell").getSize(), new InterfaceC558320LoJ() { // from class: X.0Mbf
                @Override // X.InterfaceC558320LoJ
                public final void LIZ(C408980Fu1 result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    C576010Mbk c576010Mbk2 = null;
                    C0MZL c0mzlGenerateCoverUrlModelWrapper2 = refMsgHint.generateCoverUrlModelWrapper(currentMsg, null);
                    if (c0mzlGenerateCoverUrlModelWrapper2 != null) {
                        StoryMediaSireCell storyMediaSireCell = this;
                        String str = strLIZ;
                        Pair<Integer, Integer> pair = pairLJIL;
                        String str2 = md5;
                        storyMediaSireCell.LJIJJLI(c0mzlGenerateCoverUrlModelWrapper2, str, pair, true);
                        if (str2 != null) {
                            C576010Mbk c576010Mbk3 = storyMediaSireCell.j;
                            if (c576010Mbk3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("storySireViewModel");
                            } else {
                                c576010Mbk2 = c576010Mbk3;
                            }
                            c576010Mbk2.getClass();
                            if (str2.length() != 0) {
                                c576010Mbk2.a.put(str2, c0mzlGenerateCoverUrlModelWrapper2);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC558320LoJ
                public final void onFailure(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C576020Mbl.LIZ("failed when StoryMediaSireCell updateRef.generateEncryptUrlModel");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("failed when StoryMediaSireCell updateRef.generateEncryptUrlModel");
                    sb2.append(" message->");
                    sb2.append(currentMsg);
                    IMLog.LIZJ(StringBuilderCache.release(sb2));
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMediaSireCell(ViewGroup parentView, int i, int i2) {
        super(parentView, i, i2);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.o = true;
    }

    public void LJIJJ(boolean z, RefMsgHint refMsgHint, Pair<Integer, Integer> targetSize) {
        View view;
        View viewInflate;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
        if (z) {
            View view2 = this.l;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        View view3 = null;
        if (!(refMsgContent instanceof StoryPictureContent)) {
            refMsgContent = null;
        }
        StoryPictureContent storyPictureContent = (StoryPictureContent) refMsgContent;
        if (storyPictureContent != null) {
            if (!storyPictureContent.isExchangeLocation()) {
                View view4 = this.l;
                if (view4 != null) {
                    view4.setVisibility(8);
                    return;
                }
                return;
            }
            ViewStub viewStub = this.k;
            if (viewStub != null && viewStub.getParent() != null) {
                ViewStub viewStub2 = this.k;
                if (viewStub2 != null && (viewInflate = viewStub2.inflate()) != null) {
                    this.n = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a8z);
                    this.f10501m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xz9);
                    view3 = viewInflate;
                }
                this.l = view3;
            }
            if (targetSize.getFirst().intValue() > 0 && targetSize.getSecond().intValue() > 0 && (view = this.l) != null) {
                IMViewExtKt.LJIIJ(targetSize.getFirst().intValue(), targetSize.getSecond().intValue(), view);
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = refMsgHint.getRefMsgUid();
            c0ff8.LIZ.LIZIZ = refMsgHint.getRefMsgSecUid();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "showLocationContainer-bindUser";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 374));
            TextView textView = this.f10501m;
            if (textView != null) {
                textView.setText(storyPictureContent.getPoiName());
                return;
            }
            return;
        }
        View view5 = this.l;
        if (view5 != null) {
            view5.setVisibility(8);
        }
    }

    public void LJIJJLI(final C0MZL urlModelWrapper, String callerId, Pair<Integer, Integer> targetSize, boolean z) {
        Message currentMsg;
        final RefMsgHint refMsgHint;
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(urlModelWrapper, "urlModelWrapper");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 == null || (currentMsg = interfaceC576170Mc0.getCurrentMsg()) == null || (refMsgHint = this.g) == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("引用消息 首次bind msgid = ");
        sb.append(currentMsg.getMsgId());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            if (C20456814uR.LIZIZ(currentMsg) && (refMsgHint.getRefMsgType() == 111 || refMsgHint.getRefMsgType() == 116)) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                GroupPFPHelper.LIZ(currentMsg, refMsgHint.getRefMsgId(), this.o, new ALambdaS23S1500000_13(refMsgHint, (RefMsgHint) currentMsg, (Message) this, (StoryMediaSireCell) urlModelWrapper, (C0MZL) callerId, (String) targetSize, (Pair<Integer, Integer>) 0));
                zLIZ = this.o;
            } else {
                Object obj = C581660Mkr.LIZ;
                int refMsgType = refMsgHint.getRefMsgType();
                long refMsgId = refMsgHint.getRefMsgId();
                refMsgHint.getRefMsgSecUid();
                zLIZ = C581660Mkr.LIZ(currentMsg, refMsgType, refMsgId);
            }
            urlModelWrapper.LJFF = zLIZ;
        }
        Lazy lazy = ImLongCoverRatioExperiment.LIZ;
        boolean zLIZ2 = ImLongCoverRatioExperiment.LIZ(refMsgHint.getCoverWidth(), refMsgHint.getCoverHeight());
        if (ABIMExchangeLocationSetting.LIZ()) {
            LJIJJ(urlModelWrapper.LJFF, refMsgHint, targetSize);
        }
        boolean zAreEqual = Intrinsics.areEqual(refMsgHint.getRefMsgSecUid(), C568800MCl.LIZJ());
        C0MZJ c0mzj = this.i;
        if (c0mzj != null) {
            int iIntValue = targetSize.getFirst().intValue();
            int iIntValue2 = targetSize.getSecond().intValue();
            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
            if (!(refMsgContent instanceof BaseContent)) {
                refMsgContent = null;
            }
            c0mzj.LIZ(urlModelWrapper, iIntValue, iIntValue2, callerId, zLIZ2, refMsgContent, new BaseControllerListener<ImageInfo>() { // from class: X.0Mbi
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                    View view;
                    if (ABIMExchangeLocationSetting.LIZ() && !urlModelWrapper.LJFF) {
                        BaseContent refMsgContent2 = refMsgHint.getRefMsgContent();
                        if (!(refMsgContent2 instanceof StoryPictureContent)) {
                            refMsgContent2 = null;
                        }
                        StoryPictureContent storyPictureContent = (StoryPictureContent) refMsgContent2;
                        if (storyPictureContent != null && storyPictureContent.isExchangeLocation() && (view = this.l) != null) {
                            view.setVisibility(0);
                        }
                    }
                }
            }, Boolean.valueOf(zAreEqual), currentMsg);
        }
    }
}
