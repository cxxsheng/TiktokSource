package kotlin.jvm.internal;

import X.C1379050lsi;
import X.C1379300lt7;
import X.C1379310lt8;
import X.C1379790ltu;
import X.C1379820ltx;
import X.C1380200luZ;
import X.C1380810lvY;
import X.C418520GMl;
import X.C739390Ssg;
import X.C739500Ssr;
import X.InterfaceC1379040lsh;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.property.EnableEffectReadyCheckSkipLru;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ALambdaS5S1301000_29 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1301000_29 aLambdaS5S1301000_29) {
        ((InfoStickerListView) aLambdaS5S1301000_29.l2).getUiAction().LJIIJ.invoke(Boolean.valueOf(((InfoStickerListView) aLambdaS5S1301000_29.l2).f), ((InfoStickerListView) aLambdaS5S1301000_29.l2).getCategory(), (C1380200luZ) aLambdaS5S1301000_29.l1, Integer.valueOf(aLambdaS5S1301000_29.i4), aLambdaS5S1301000_29.s0, new ALambdaS554S0200000_29((InfoStickerListView.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l3, (C1380200luZ) aLambdaS5S1301000_29.l1, 111));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1301000_29 aLambdaS5S1301000_29) {
        String str;
        String str2;
        String string;
        String string2;
        String str3;
        if (!NetworkUtils.isNetworkAvailable(((InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2).a.getContext())) {
            CreativeStyleToastFactory.LIZJ(((InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2).a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
        } else {
            C1379310lt8 c1379310lt8 = new C1379310lt8();
            InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter = (InfoStickerRecyclerViewAdapter) aLambdaS5S1301000_29.l3;
            InfoStickerEffect infoStickerEffect = (InfoStickerEffect) aLambdaS5S1301000_29.l1;
            String str4 = "表情";
            String str5 = "";
            if (infoStickerRecyclerViewAdapter.g) {
                str = "表情";
            } else {
                C1379050lsi c1379050lsi = infoStickerRecyclerViewAdapter.b;
                if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
                    str = "";
                }
            }
            c1379310lt8.LIZ = str;
            c1379310lt8.LIZ(infoStickerEffect.getId());
            String resourceId = infoStickerEffect.getResourceId();
            if (resourceId == null) {
                resourceId = "";
            }
            c1379310lt8.LIZJ = resourceId;
            C1379300lt7.LJ(c1379310lt8);
            if (FileUtils.LIZ(((InfoStickerEffect) aLambdaS5S1301000_29.l1).getUnzipPath())) {
                InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder = (InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2;
                InfoStickerEffect infoStickerEffect2 = (InfoStickerEffect) aLambdaS5S1301000_29.l1;
                int i = aLambdaS5S1301000_29.i4;
                String str6 = aLambdaS5S1301000_29.s0;
                defaultInfoStickerViewHolder.getClass();
                Effect effectLIZ = C1379790ltu.LIZ(infoStickerEffect2);
                String strLIZJ = C739500Ssr.LIZJ(effectLIZ);
                InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter2 = defaultInfoStickerViewHolder.e;
                InterfaceC1379550ltW interfaceC1379550ltW = infoStickerRecyclerViewAdapter2.c;
                C1379050lsi c1379050lsi2 = infoStickerRecyclerViewAdapter2.b;
                if (c1379050lsi2 != null && (str3 = c1379050lsi2.LIZIZ) != null) {
                    str4 = str3;
                }
                int i2 = i + 1;
                String id = infoStickerEffect2.getId();
                C1379050lsi c1379050lsi3 = defaultInfoStickerViewHolder.e.b;
                if (c1379050lsi3 == null || (string = Long.valueOf(c1379050lsi3.LIZ).toString()) == null) {
                    string = "";
                }
                EditStickerPanelMobHelperKt.LJII(interfaceC1379550ltW, str4, strLIZJ, "other", id, false, i2, string, null, false);
                InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter3 = defaultInfoStickerViewHolder.e;
                InterfaceC1379660lth interfaceC1379660lth = infoStickerRecyclerViewAdapter3.e;
                StickerMobParams stickerMobParamsLIZ = C1379820ltx.LIZ(infoStickerRecyclerViewAdapter3.b);
                InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter4 = defaultInfoStickerViewHolder.e;
                String creationId = infoStickerRecyclerViewAdapter4.c.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = "";
                }
                stickerMobParamsLIZ.setCreationId(creationId);
                stickerMobParamsLIZ.setStickerType(strLIZJ);
                stickerMobParamsLIZ.setPropId(infoStickerEffect2.getId());
                C1379050lsi c1379050lsi4 = infoStickerRecyclerViewAdapter4.b;
                if (c1379050lsi4 == null || (string2 = Long.valueOf(c1379050lsi4.LIZ).toString()) == null) {
                    string2 = "";
                }
                stickerMobParamsLIZ.setTabId(string2);
                stickerMobParamsLIZ.setPanelPosition(i);
                String shootWay = infoStickerRecyclerViewAdapter4.c.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                stickerMobParamsLIZ.setShootWay(shootWay);
                stickerMobParamsLIZ.setMultiContent(infoStickerRecyclerViewAdapter4.c.LIZ());
                stickerMobParamsLIZ.setContentType(infoStickerRecyclerViewAdapter4.c.getContentType());
                stickerMobParamsLIZ.setContentSource(infoStickerRecyclerViewAdapter4.c.getContentSource());
                interfaceC1379660lth.LIZIZ(effectLIZ, stickerMobParamsLIZ);
                defaultInfoStickerViewHolder.e.e.we(true);
                if (!C739500Ssr.LJIILIIL(C1379790ltu.LIZ(infoStickerEffect2))) {
                    InfoStickerItem infoStickerItem = new InfoStickerItem();
                    InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter5 = defaultInfoStickerViewHolder.e;
                    String effectId = infoStickerEffect2.getEffectId();
                    if (effectId == null) {
                        effectId = "";
                    }
                    infoStickerItem.setEffectId(effectId);
                    infoStickerItem.setIconUrl(str6);
                    infoStickerItem.setEmoji(infoStickerRecyclerViewAdapter5.g);
                    String name = infoStickerEffect2.getName();
                    if (name != null) {
                        str5 = name;
                    }
                    infoStickerItem.setName(str5);
                    infoStickerItem.setInfoStickerEffect(infoStickerEffect2);
                    defaultInfoStickerViewHolder.e.f.LIZIZ(infoStickerItem);
                }
                InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter6 = (InfoStickerRecyclerViewAdapter) aLambdaS5S1301000_29.l3;
                InfoStickerEffect infoStickerEffect3 = (InfoStickerEffect) aLambdaS5S1301000_29.l1;
                infoStickerRecyclerViewAdapter6.getClass();
                if (((Boolean) EnableEffectReadyCheckSkipLru.LIZ.getValue()).booleanValue()) {
                    infoStickerRecyclerViewAdapter6.d.LJIIL(C1379790ltu.LIZ(infoStickerEffect3));
                }
            } else if (!NetworkUtils.isNetworkAvailable(((InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2).a.getContext())) {
                CreativeStyleToastFactory.LIZJ(((InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2).a.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112620));
            } else {
                ((InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2).c.setVisibility(0);
                ((InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2).c.setProgress(0);
                final InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter7 = (InfoStickerRecyclerViewAdapter) aLambdaS5S1301000_29.l3;
                final String str7 = aLambdaS5S1301000_29.s0;
                final InfoStickerEffect infoStickerEffect4 = (InfoStickerEffect) aLambdaS5S1301000_29.l1;
                final InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder2 = (InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder) aLambdaS5S1301000_29.l2;
                final int i3 = aLambdaS5S1301000_29.i4;
                C1379050lsi c1379050lsi5 = infoStickerRecyclerViewAdapter7.b;
                if (c1379050lsi5 != null) {
                    str2 = c1379050lsi5.LIZJ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, "zaizai")) {
                    infoStickerRecyclerViewAdapter7.d.xc(new InterfaceC1379040lsh() { // from class: X.0ltr
                        @Override // X.InterfaceC1379040lsh
                        public final void onProgress(int i4) {
                            defaultInfoStickerViewHolder2.c.setProgress(i4);
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(InfoStickerEffect infoStickerEffect5) {
                            String str8;
                            String string3;
                            InfoStickerEffect response = infoStickerEffect5;
                            Intrinsics.checkNotNullParameter(response, "response");
                            defaultInfoStickerViewHolder2.c.setProgress(100);
                            defaultInfoStickerViewHolder2.c.setVisibility(4);
                            String strLIZJ2 = C739500Ssr.LIZJ(C1379790ltu.LIZ(response));
                            InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter8 = infoStickerRecyclerViewAdapter7;
                            InterfaceC1379550ltW interfaceC1379550ltW2 = infoStickerRecyclerViewAdapter8.c;
                            C1379050lsi c1379050lsi6 = infoStickerRecyclerViewAdapter8.b;
                            if (c1379050lsi6 == null || (str8 = c1379050lsi6.LIZIZ) == null) {
                                str8 = "表情";
                            }
                            int i4 = i3 + 1;
                            String id2 = infoStickerEffect4.getId();
                            C1379050lsi c1379050lsi7 = infoStickerRecyclerViewAdapter7.b;
                            String str9 = "";
                            if (c1379050lsi7 == null || (string3 = Long.valueOf(c1379050lsi7.LIZ).toString()) == null) {
                                string3 = "";
                            }
                            EditStickerPanelMobHelperKt.LJII(interfaceC1379550ltW2, str8, strLIZJ2, "other", id2, false, i4, string3, null, false);
                            C1379300lt7.LJFF(infoStickerEffect4.getId());
                            InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter9 = infoStickerRecyclerViewAdapter7;
                            InfoStickerEffect infoStickerEffect6 = infoStickerEffect4;
                            int i5 = i3;
                            InterfaceC1379660lth interfaceC1379660lth2 = infoStickerRecyclerViewAdapter9.e;
                            Effect effectLIZ2 = C1379790ltu.LIZ(response);
                            StickerMobParams stickerMobParamsLIZ2 = C1379820ltx.LIZ(infoStickerRecyclerViewAdapter9.b);
                            String creationId2 = infoStickerRecyclerViewAdapter9.c.getEditContextModel().getCreationId();
                            if (creationId2 == null) {
                                creationId2 = "";
                            }
                            stickerMobParamsLIZ2.setCreationId(creationId2);
                            stickerMobParamsLIZ2.setStickerType(strLIZJ2);
                            stickerMobParamsLIZ2.setPropId(infoStickerEffect6.getId());
                            stickerMobParamsLIZ2.setPanelPosition(i5);
                            String shootWay2 = infoStickerRecyclerViewAdapter9.c.getEditReportModel().getShootWay();
                            if (shootWay2 == null) {
                                shootWay2 = "";
                            }
                            stickerMobParamsLIZ2.setShootWay(shootWay2);
                            stickerMobParamsLIZ2.setMultiContent(infoStickerRecyclerViewAdapter9.c.LIZ());
                            stickerMobParamsLIZ2.setContentType(infoStickerRecyclerViewAdapter9.c.getContentType());
                            stickerMobParamsLIZ2.setContentSource(infoStickerRecyclerViewAdapter9.c.getContentSource());
                            interfaceC1379660lth2.LIZIZ(effectLIZ2, stickerMobParamsLIZ2);
                            infoStickerRecyclerViewAdapter7.e.we(true);
                            if (!C739500Ssr.LJIILIIL(C1379790ltu.LIZ(response))) {
                                InfoStickerItem infoStickerItem2 = new InfoStickerItem();
                                String str10 = str7;
                                InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter10 = infoStickerRecyclerViewAdapter7;
                                InfoStickerEffect infoStickerEffect7 = infoStickerEffect4;
                                infoStickerItem2.setIconUrl(str10);
                                infoStickerItem2.setEmoji(infoStickerRecyclerViewAdapter10.g);
                                String name2 = infoStickerEffect7.getName();
                                if (name2 != null) {
                                    str9 = name2;
                                }
                                infoStickerItem2.setName(str9);
                                infoStickerItem2.setInfoStickerEffect(infoStickerEffect7);
                                infoStickerRecyclerViewAdapter7.f.LIZIZ(infoStickerItem2);
                            }
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(InfoStickerEffect infoStickerEffect5, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            defaultInfoStickerViewHolder2.c.setVisibility(4);
                            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112620, defaultInfoStickerViewHolder2.a.getContext());
                            String id2 = infoStickerEffect4.getId();
                            int i4 = exception.LIZ;
                            String str8 = exception.LIZIZ;
                            if (str8 == null) {
                                str8 = "";
                            }
                            C1379300lt7.LIZ(i4, id2, str8);
                        }
                    }, infoStickerEffect4);
                } else {
                    final String effectId2 = infoStickerEffect4.getEffectId();
                    if (effectId2 != null) {
                        C1380810lvY.LIZ(new ALambdaS913S0100000_29(defaultInfoStickerViewHolder2, 1170), AFLambdaS327S0000000_29.get$arr$(758));
                        ToolsLogUtil.d(C418520GMl.LIZIZ, "InfoStickerRecyclerViewContainer.kt, DefaultInfoStickerViewHolder, sticker load, 信息化面板");
                        infoStickerRecyclerViewAdapter7.e.LIZJ(effectId2);
                        infoStickerRecyclerViewAdapter7.d.li(effectId2, new IFetchEffectListener() { // from class: X.0ltq
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect) {
                                String effectId3;
                                String strLIZJ2;
                                String str8;
                                String string3;
                                String string4;
                                Effect effect2 = effect;
                                defaultInfoStickerViewHolder2.c.setProgress(100);
                                defaultInfoStickerViewHolder2.c.setVisibility(4);
                                InterfaceC1379660lth interfaceC1379660lth2 = infoStickerRecyclerViewAdapter7.e;
                                if (effect2 != null) {
                                    effectId3 = effect2.getEffectId();
                                } else {
                                    effectId3 = null;
                                }
                                if (interfaceC1379660lth2.LJ(effectId3)) {
                                    if (effect2 != null) {
                                        strLIZJ2 = C739500Ssr.LIZJ(effect2);
                                    } else {
                                        strLIZJ2 = LiveAudienceAvatarConfig.DEFAULT;
                                    }
                                    InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter8 = infoStickerRecyclerViewAdapter7;
                                    InterfaceC1379550ltW interfaceC1379550ltW2 = infoStickerRecyclerViewAdapter8.c;
                                    C1379050lsi c1379050lsi6 = infoStickerRecyclerViewAdapter8.b;
                                    if (c1379050lsi6 == null || (str8 = c1379050lsi6.LIZIZ) == null) {
                                        str8 = "表情";
                                    }
                                    int i4 = i3 + 1;
                                    String id2 = infoStickerEffect4.getId();
                                    C1379050lsi c1379050lsi7 = infoStickerRecyclerViewAdapter7.b;
                                    String str9 = "";
                                    if (c1379050lsi7 == null || (string3 = Long.valueOf(c1379050lsi7.LIZ).toString()) == null) {
                                        string3 = "";
                                    }
                                    EditStickerPanelMobHelperKt.LJII(interfaceC1379550ltW2, str8, strLIZJ2, "other", id2, false, i4, string3, null, false);
                                    C1379300lt7.LJFF(infoStickerEffect4.getId());
                                    if (effect2 != null) {
                                        InfoStickerEffect infoStickerEffect5 = infoStickerEffect4;
                                        InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter9 = infoStickerRecyclerViewAdapter7;
                                        String str10 = effectId2;
                                        int i5 = i3;
                                        String designer_nickname = effect2.getDesigner_nickname();
                                        if (designer_nickname == null || designer_nickname.length() == 0) {
                                            effect2.setDesigner_nickname(infoStickerEffect5.getLoki_effect().getDesigner_nickname());
                                        }
                                        InterfaceC1379660lth interfaceC1379660lth3 = infoStickerRecyclerViewAdapter9.e;
                                        StickerMobParams stickerMobParamsLIZ2 = C1379820ltx.LIZ(infoStickerRecyclerViewAdapter9.b);
                                        String creationId2 = infoStickerRecyclerViewAdapter9.c.getEditContextModel().getCreationId();
                                        if (creationId2 == null) {
                                            creationId2 = "";
                                        }
                                        stickerMobParamsLIZ2.setCreationId(creationId2);
                                        stickerMobParamsLIZ2.setStickerType(strLIZJ2);
                                        stickerMobParamsLIZ2.setPropId(str10);
                                        C1379050lsi c1379050lsi8 = infoStickerRecyclerViewAdapter9.b;
                                        if (c1379050lsi8 == null || (string4 = Long.valueOf(c1379050lsi8.LIZ).toString()) == null) {
                                            string4 = "";
                                        }
                                        stickerMobParamsLIZ2.setTabId(string4);
                                        stickerMobParamsLIZ2.setPanelPosition(i5);
                                        String shootWay2 = infoStickerRecyclerViewAdapter9.c.getEditReportModel().getShootWay();
                                        if (shootWay2 == null) {
                                            shootWay2 = "";
                                        }
                                        stickerMobParamsLIZ2.setShootWay(shootWay2);
                                        stickerMobParamsLIZ2.setMultiContent(infoStickerRecyclerViewAdapter9.c.LIZ());
                                        stickerMobParamsLIZ2.setContentType(infoStickerRecyclerViewAdapter9.c.getContentType());
                                        stickerMobParamsLIZ2.setContentSource(infoStickerRecyclerViewAdapter9.c.getContentSource());
                                        interfaceC1379660lth3.LIZIZ(effect2, stickerMobParamsLIZ2);
                                        if (((Boolean) EnableEffectReadyCheckSkipLru.LIZ.getValue()).booleanValue()) {
                                            infoStickerRecyclerViewAdapter9.d.LJIIL(C1379790ltu.LIZ(infoStickerEffect5));
                                        }
                                    }
                                    infoStickerRecyclerViewAdapter7.e.we(true);
                                    if (!C739500Ssr.LJIILIIL(effect2)) {
                                        InfoStickerItem infoStickerItem2 = new InfoStickerItem();
                                        InfoStickerEffect infoStickerEffect6 = infoStickerEffect4;
                                        String str11 = str7;
                                        InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter10 = infoStickerRecyclerViewAdapter7;
                                        String effectId4 = infoStickerEffect6.getEffectId();
                                        if (effectId4 == null) {
                                            effectId4 = "";
                                        }
                                        infoStickerItem2.setEffectId(effectId4);
                                        infoStickerItem2.setIconUrl(str11);
                                        infoStickerItem2.setEmoji(infoStickerRecyclerViewAdapter10.g);
                                        String name2 = infoStickerEffect6.getName();
                                        if (name2 != null) {
                                            str9 = name2;
                                        }
                                        infoStickerItem2.setName(str9);
                                        infoStickerRecyclerViewAdapter7.f.LIZIZ(infoStickerItem2);
                                    }
                                }
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(Effect effect, com.ss.android.ugc.effectmanager.common.task.ExceptionResult e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                defaultInfoStickerViewHolder2.c.setVisibility(4);
                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112620, defaultInfoStickerViewHolder2.a.getContext());
                                String id2 = infoStickerEffect4.getId();
                                int errorCode = e.getErrorCode();
                                String msg = e.getMsg();
                                if (msg == null) {
                                    msg = "";
                                }
                                C1379300lt7.LIZ(errorCode, id2, msg);
                            }
                        });
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1301000_29(InfoStickerListView infoStickerListView, C1380200luZ c1380200luZ, int i, String str, InfoStickerListView.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = infoStickerListView;
        this.l1 = c1380200luZ;
        this.i4 = i;
        this.s0 = str;
        this.l3 = defaultInfoStickerViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1301000_29(InfoStickerRecyclerViewAdapter.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder, InfoStickerEffect infoStickerEffect, int i, String str, InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = defaultInfoStickerViewHolder;
        this.l1 = infoStickerEffect;
        this.i4 = i;
        this.s0 = str;
        this.l3 = infoStickerRecyclerViewAdapter;
    }
}
