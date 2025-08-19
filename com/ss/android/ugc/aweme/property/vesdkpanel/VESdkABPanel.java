package com.ss.android.ugc.aweme.property.vesdkpanel;

import X.AbstractC1350905Ai;
import X.C2317371Fga;
import X.InterfaceC1783460wOz;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.PropertyStore;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class VESdkABPanel extends AbstractC1350905Ai {
    public final List<PanelEntity> panelEntities;

    @Override // X.AbstractC1350905Ai
    public List<PanelEntity> getPanelEntities() {
        return this.panelEntities;
    }

    @Override // X.AbstractC1350905Ai
    public void clearAll() {
        PropertyStore propertyStoreLJIIIIZZ = C2317371Fga.LJJIIJZLJL.LJIIIIZZ();
        synchronized (propertyStoreLJIIIIZZ) {
            propertyStoreLJIIIIZZ.LIZIZ.clear();
            propertyStoreLJIIIIZZ.LIZ.edit().clear().apply();
        }
    }

    public VESdkABPanel() {
        C2317371Fga.LJJIIJZLJL.getClass();
        HashMap map = (HashMap) VESDKABManager.LJII();
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            final InterfaceC1783460wOz interfaceC1783460wOz = (InterfaceC1783460wOz) ((Map.Entry) it.next()).getValue();
            arrayList.add(new PanelEntity() { // from class: X.0wOy
                @Override // com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity
                public final void getOption() {
                }

                @Override // com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity
                public final PanelEntity.EditKind LIZ() {
                    if (interfaceC1783460wOz.type() == PropertyStore.PropertyType.Boolean) {
                        return PanelEntity.EditKind.CheckBox;
                    }
                    return PanelEntity.EditKind.String;
                }

                @Override // com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity
                public final String getKey() {
                    String strKey = interfaceC1783460wOz.key();
                    Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
                    return strKey;
                }

                @Override // com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity
                public final String LIZIZ() {
                    return C2317371Fga.LJJIIJZLJL.LIZ(interfaceC1783460wOz).getFirst().toString();
                }

                @Override // com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity
                public final CharSequence getDescription() {
                    String str;
                    Pair<Object, Integer> pairLIZ = C2317371Fga.LJJIIJZLJL.LIZ(interfaceC1783460wOz);
                    Object first = pairLIZ.getFirst();
                    int iIntValue = pairLIZ.getSecond().intValue();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "[ ");
                    int length = spannableStringBuilder.length();
                    if (iIntValue == 0) {
                        spannableStringBuilder.append((CharSequence) " mock:").append((CharSequence) first.toString());
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), length, spannableStringBuilder.length(), 33);
                    } else {
                        if (iIntValue == 1) {
                            str = " server:";
                        } else {
                            str = " default:";
                        }
                        spannableStringBuilder.append((CharSequence) str).append((CharSequence) first.toString());
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-7829368), length, spannableStringBuilder.length(), 33);
                    }
                    SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " ]");
                    Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "let(...)");
                    return spannableStringBuilderAppend;
                }

                @Override // com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity
                public final boolean filter(String str) {
                    if (str != null) {
                        String strKey = interfaceC1783460wOz.key();
                        Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) strKey, (CharSequence) str, false, 2, (Object) null)) {
                            return false;
                        }
                    }
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity
                public final void LIZJ(String str) {
                    VESDKABManager vESDKABManager = C2317371Fga.LJJIIJZLJL;
                    InterfaceC1783460wOz property = interfaceC1783460wOz;
                    vESDKABManager.getClass();
                    Intrinsics.checkNotNullParameter(property, "property");
                    if (str == null) {
                        PropertyStore propertyStoreLJIIIIZZ = vESDKABManager.LJIIIIZZ();
                        synchronized (propertyStoreLJIIIIZZ) {
                            propertyStoreLJIIIIZZ.LIZIZ.remove(property.key());
                            property.supportPersist();
                            propertyStoreLJIIIIZZ.LIZ.edit().remove(property.key()).apply();
                        }
                        return;
                    }
                    PropertyStore.PropertyType propertyTypeType = property.type();
                    if (propertyTypeType != null) {
                        int i = C1764800vut.LIZIZ[propertyTypeType.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i == 5) {
                                            vESDKABManager.LJIIIIZZ().LJIIIZ(property, str);
                                            return;
                                        }
                                    } else {
                                        vESDKABManager.LJIIIIZZ().LJI(property, Float.parseFloat(str));
                                        return;
                                    }
                                } else {
                                    vESDKABManager.LJIIIIZZ().LJIIIIZZ(property, Long.parseLong(str));
                                    return;
                                }
                            } else {
                                vESDKABManager.LJIIIIZZ().LJII(property, Integer.parseInt(str));
                                return;
                            }
                        } else {
                            try {
                                vESDKABManager.LJIIIIZZ().LJFF(property, Boolean.parseBoolean(str));
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves", "seabpanva", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                    }
                    throw new NoWhenBranchMatchedException();
                }
            });
        }
        this.panelEntities = arrayList;
    }
}
