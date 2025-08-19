package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.C0MZK;
import X.C0MZL;
import X.C20456814uR;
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
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCellNewStyle;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.exview.ImImageView;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryMediaSireCellNewStyle extends SireCellNewStyleWithTextAndIcon {

    /* renamed from: m, reason: collision with root package name */
    public boolean f10502m;
    public C576010Mbk n;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon, X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        super.LJFF();
        this.n = C576000Mbj.LIZ(this.f);
    }

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        super.LJIILIIL();
        C575940Mbd.LIZJ(this.e, this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMediaSireCellNewStyle(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c59);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.f10502m = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
    public final void LJIJJ(final Message currentMessage, final RefMsgHint refHint) {
        final String md5;
        C0MZL c0mzl;
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        BaseContent baseContent = null;
        C0MZL c0mzlGenerateCoverUrlModelWrapper = refHint.generateCoverUrlModelWrapper(currentMessage, null);
        if (c0mzlGenerateCoverUrlModelWrapper == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("urlModelWrap is null when StoryMediaSireCell updateRef");
            sb.append(" message->");
            sb.append(currentMessage);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        BaseContent refMsgContent = refHint.getRefMsgContent();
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
        C576010Mbk c576010Mbk = this.n;
        if (c576010Mbk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storySireViewModel");
            c576010Mbk = null;
        }
        c576010Mbk.getClass();
        if (md5 != null && md5.length() != 0 && (c0mzl = (C0MZL) ((LinkedHashMap) c576010Mbk.a).get(md5)) != null) {
            LJJIIZ(c0mzl, strLIZ, true);
            return;
        }
        LJJIIZ(c0mzlGenerateCoverUrlModelWrapper, strLIZ, true);
        BaseContent refMsgContent2 = refHint.getRefMsgContent();
        if (refMsgContent2 instanceof BaseContent) {
            baseContent = refMsgContent2;
        }
        EncryptUrlModel encryptUrlModelLIZIZ2 = C575940Mbd.LIZIZ(baseContent);
        if (encryptUrlModelLIZIZ2 == null) {
            return;
        }
        SireCellNewStyleWithTextAndIcon.LJJIFFI();
        SireCellNewStyleWithTextAndIcon.LJJI();
        ClarityGear clarityGearLJI = LongPictureLoadUtil.LJI(refMsgContent);
        InterfaceC558570Loi c572880MSd = encryptUrlModelLIZIZ;
        if (encryptUrlModelLIZIZ == null) {
            c572880MSd = new C572880MSd();
        }
        encryptUrlModelLIZIZ2.fetchUrlList(C575400Mal.LIZIZ(clarityGearLJI, c572880MSd, "StoryMediaSireCell").getSize(), new InterfaceC558320LoJ() { // from class: X.0Mbg
            @Override // X.InterfaceC558320LoJ
            public final void LIZ(C408980Fu1 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C576010Mbk c576010Mbk2 = null;
                C0MZL c0mzlGenerateCoverUrlModelWrapper2 = refHint.generateCoverUrlModelWrapper(currentMessage, null);
                if (c0mzlGenerateCoverUrlModelWrapper2 != null) {
                    StoryMediaSireCellNewStyle storyMediaSireCellNewStyle = this;
                    String str = strLIZ;
                    String str2 = md5;
                    storyMediaSireCellNewStyle.LJJIIZ(c0mzlGenerateCoverUrlModelWrapper2, str, true);
                    if (str2 != null) {
                        C576010Mbk c576010Mbk3 = storyMediaSireCellNewStyle.n;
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
                sb2.append(currentMessage);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
            }
        });
    }

    public final void LJJIIZ(final C0MZL c0mzl, final String str, boolean z) {
        final Message currentMsg;
        final RefMsgHint refMsgHint;
        boolean zLIZ;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 == null || (currentMsg = interfaceC576170Mc0.getCurrentMsg()) == null || (refMsgHint = this.g) == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("引用消息 首次bind msgid = ");
        sb.append(currentMsg.getMsgId());
        BaseContent baseContent = null;
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            if (C20456814uR.LIZIZ(currentMsg) && (refMsgHint.getRefMsgType() == 111 || refMsgHint.getRefMsgType() == 116)) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                GroupPFPHelper.LIZ(currentMsg, refMsgHint.getRefMsgId(), this.f10502m, new Function2<Long, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCellNewStyle$bindMedia$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Long l, Boolean bool) {
                        boolean z2;
                        long jLongValue = l.longValue();
                        boolean zBooleanValue = bool.booleanValue();
                        if (jLongValue == refMsgHint.getRefMsgId() && !zBooleanValue) {
                            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_PFP;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("引用消息查询到对应消息后 重新bind msgid = ");
                            sb2.append(currentMsg.getMsgId());
                            IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        StoryMediaSireCellNewStyle storyMediaSireCellNewStyle = this;
                        if (z2 != storyMediaSireCellNewStyle.f10502m) {
                            storyMediaSireCellNewStyle.f10502m = z2;
                            C0MZL c0mzl2 = c0mzl;
                            c0mzl2.LJFF = z2;
                            storyMediaSireCellNewStyle.LJJIIZ(c0mzl2, str, false);
                        }
                        return Unit.INSTANCE;
                    }
                });
                zLIZ = this.f10502m;
            } else {
                Object obj = C581660Mkr.LIZ;
                int refMsgType = refMsgHint.getRefMsgType();
                long refMsgId = refMsgHint.getRefMsgId();
                refMsgHint.getRefMsgSecUid();
                zLIZ = C581660Mkr.LIZ(currentMsg, refMsgType, refMsgId);
            }
            c0mzl.LJFF = zLIZ;
        }
        RemoteImageView remoteImageView = this.j;
        ImImageView imImageView = this.k;
        int iLJJIFFI = SireCellNewStyleWithTextAndIcon.LJJIFFI();
        int iLJJI = SireCellNewStyleWithTextAndIcon.LJJI();
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        if (refMsgContent instanceof BaseContent) {
            baseContent = refMsgContent;
        }
        C0MZK.LIZ(remoteImageView, imImageView, c0mzl, str, iLJJIFFI, iLJJI, baseContent, new BaseControllerListener<ImageInfo>() { // from class: X.0Mbm
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onFinalImageSet(String str2, Object obj2, Animatable animatable) {
            }
        });
    }
}
