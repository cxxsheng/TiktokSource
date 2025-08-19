package com.ss.android.ugc.aweme.im.sdk.chat.input.live;

import X.AbstractC1718440ui7;
import X.C20841716aK;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.ILiveChannelService;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.api.LiveAdvancedNoticeApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeSettingModel;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class LiveChannelServiceImpl implements ILiveChannelService {
    public static volatile LiveChannelServiceImpl LIZ;

    public static LiveChannelServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LiveChannelServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveChannelServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.16aK] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.ILiveChannelService
    public final C20841716aK LIZ(InputPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new AbstractC1718440ui7(params) { // from class: X.16aK
            public final int LJIIJ;

            @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
            public final int LJ() {
                return R.drawable.im_ic_livenotice;
            }

            @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
            public final int LJFF() {
                return R.string.__res_0x7f1143bd;
            }

            @Override // X.AbstractC1718440ui7
            public final int LJIIJ() {
                return R.drawable.im_ic_livenotice;
            }

            @Override // X.AbstractC1722200uoB
            public final int LIZLLL() {
                return this.LJIIJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
                this.LJIIJ = 17;
            }

            @Override // X.AbstractC1722200uoB
            public final boolean LJII(final Context context, final Fragment fragment) {
                long jLongValue;
                Intrinsics.checkNotNullParameter(context, "context");
                if (!(context instanceof FragmentActivity)) {
                    return false;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.LIZ.getConversationId());
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII)) {
                    Intrinsics.checkNotNull(conversationLJII);
                    if (!conversationLJII.isMember()) {
                        DmtToast.makeNeutralToast(context, R.string.__res_0x7f11488a).show();
                    } else {
                        if (c1838840xqJ.LIZJ().LJII(conversationLJII)) {
                            DmtToast.makeNeutralToast(context, R.string.__res_0x7f1140b0).show();
                            return false;
                        }
                        if (conversationLJII.isDissolved()) {
                            DmtToast.makeNeutralToast(context, R.string.__res_0x7f114133).show();
                            return false;
                        }
                    }
                    return false;
                }
                LiveAdvancedNoticeApi.LIZ.getClass();
                int iIntValue = ((Number) new C409430Fuk(Boolean.valueOf(LiveAdvancedNoticeApi.Companion.LIZIZ()), 1).LIZ(0)).intValue();
                LiveAdvancedNoticeApi liveAdvancedNoticeApiLIZ = LiveAdvancedNoticeApi.Companion.LIZ();
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.LIZ.LIZ.getConversationId());
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                C1831510xeU.LIZJ(liveAdvancedNoticeApiLIZ.getImAdvancedNoticeSetting(jLongValue, iIntValue), new ApiObserver<ImAdvancedNoticeSettingModel>() { // from class: X.16aB
                    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onError(java.lang.Throwable r4) {
                        /*
                            r3 = this;
                            java.lang.String r0 = "e"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            super.onError(r4)
                            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                            if (r0 == 0) goto L3e
                            r2 = r4
                            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r2 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r2
                            int r1 = r2.getErrorCode()
                            r0 = 7604(0x1db4, float:1.0655E-41)
                            if (r1 != r0) goto L3e
                            android.content.Context r1 = r2
                            java.lang.String r0 = r2.getErrorMsg()
                            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
                            r0.show()
                        L24:
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "get summary error!!"
                            r1.append(r0)
                            java.lang.String r0 = r4.getMessage()
                            r1.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "IMLiveAdvanceNoticeChannel"
                            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r0, r1)
                            return
                        L3e:
                            android.content.Context r1 = r2
                            r0 = 2131839603(0x7f114a73, float:1.9312462E38)
                            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
                            r0.show()
                            goto L24
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C20840816aB.onError(java.lang.Throwable):void");
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel) {
                        Integer numValueOf;
                        int i;
                        final ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel2 = imAdvancedNoticeSettingModel;
                        if (imAdvancedNoticeSettingModel2 != null && (numValueOf = Integer.valueOf(imAdvancedNoticeSettingModel2.status_code)) != null) {
                            if (numValueOf.intValue() == 0) {
                                final InputPanelParams inputPanelParams = this.d.LIZ;
                                final FragmentActivity fragmentActivity = (FragmentActivity) context;
                                final Fragment fragment2 = fragment;
                                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(inputPanelParams.LIZ.getConversationId());
                                if (longOrNull2 != null) {
                                    final long jLongValue2 = longOrNull2.longValue();
                                    final C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
                                    Intrinsics.checkNotNull(c20841816aLLLD);
                                    if (StringsKt__StringsJVMKt.equals$default(inputPanelParams.LJIJI.get("source"), "plus_panel", false, 2, null)) {
                                        i = 13;
                                    } else if (StringsKt__StringsJVMKt.equals$default(inputPanelParams.LJIJI.get("source"), "acb", false, 2, null)) {
                                        i = 14;
                                    } else {
                                        i = 4;
                                    }
                                    C20841816aL c20841816aLLLD2 = LiveOuterService.LLLLLLIL().LLD();
                                    InterfaceC20844216aj interfaceC20844216aj = new InterfaceC20844216aj() { // from class: X.16aC
                                        @Override // X.InterfaceC20844216aj
                                        public final void LIZIZ() {
                                        }

                                        @Override // X.InterfaceC20844216aj
                                        public final void LIZJ(Long l) {
                                        }

                                        @Override // X.InterfaceC20844216aj
                                        public final void LIZ() {
                                            LiveAdvancedNoticeApi.LIZ.getClass();
                                            if (LiveAdvancedNoticeApi.Companion.LIZIZ()) {
                                                imAdvancedNoticeSettingModel2.LJJZZI();
                                            }
                                            C20841416aH c20841416aH = LiveAdvanceNoticeBottomSheetDialog.Companion;
                                            FragmentActivity fragmentActivity2 = fragmentActivity;
                                            long j = jLongValue2;
                                            ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel3 = imAdvancedNoticeSettingModel2;
                                            Fragment fragment3 = fragment2;
                                            String str = inputPanelParams.LJIJI.get("source");
                                            c20841416aH.getClass();
                                            C20841416aH.LIZ(fragmentActivity2, j, imAdvancedNoticeSettingModel3, fragment3, str, null);
                                        }

                                        @Override // X.InterfaceC20844216aj
                                        public final void LIZLLL(Map<String, String> map) {
                                            Intrinsics.checkNotNullParameter(map, "map");
                                            C20841816aL c20841816aL = (C20841816aL) c20841816aLLLD;
                                            c20841816aL.getClass();
                                            Lazy lazy = ServiceCache.LIZ;
                                            IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
                                            if (iAnnouncementService == null) {
                                                C1EWD.LIZJ(6, c20841816aL.LIZ, "null inner announcementService,skip open!!");
                                            } else if (iAnnouncementService.enableAnnounceGroupOpt()) {
                                                return;
                                            }
                                            String str = map.get("chosenAnnouncementId");
                                            if (str == null) {
                                                return;
                                            }
                                            try {
                                                LiveAdvancedNoticeApi.LIZ.getClass();
                                                if (LiveAdvancedNoticeApi.Companion.LIZIZ()) {
                                                    imAdvancedNoticeSettingModel2.LJJZZI();
                                                }
                                                C20841416aH c20841416aH = LiveAdvanceNoticeBottomSheetDialog.Companion;
                                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                                long j = jLongValue2;
                                                ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel3 = imAdvancedNoticeSettingModel2;
                                                Fragment fragment3 = fragment2;
                                                String str2 = inputPanelParams.LJIJI.get("source");
                                                Long lValueOf = Long.valueOf(Long.parseLong(str));
                                                c20841416aH.getClass();
                                                C20841416aH.LIZ(fragmentActivity2, j, imAdvancedNoticeSettingModel3, fragment3, str2, lValueOf);
                                            } catch (NumberFormatException e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.pa.cha1.IMLiveAdvanceNoticeChannel$openLiveAnnounceService$1", "onDataBack", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                            }
                                        }
                                    };
                                    Pair[] pairArr = new Pair[2];
                                    pairArr[0] = TuplesKt.to("group_id", String.valueOf(jLongValue2));
                                    String str = inputPanelParams.LJIJI.get("source");
                                    if (str == null) {
                                        str = "";
                                    }
                                    pairArr[1] = TuplesKt.to("source", str);
                                    c20841816aLLLD2.LIZLLL(fragmentActivity, null, interfaceC20844216aj, null, i, null, MapsKt__MapsKt.mutableMapOf(pairArr));
                                    return;
                                }
                                return;
                            }
                            if (numValueOf.intValue() == 7604) {
                                DmtToast.makeNeutralToast(context, imAdvancedNoticeSettingModel2.status_msg).show();
                                return;
                            }
                        }
                        DmtToast.makeNeutralToast(context, R.string.__res_0x7f114a73).show();
                    }
                }, null);
                C1719980ukb.LIZIZ(this.LJIIJ, this.LIZ.LIZ.getConversationId());
                return true;
            }
        };
    }
}
