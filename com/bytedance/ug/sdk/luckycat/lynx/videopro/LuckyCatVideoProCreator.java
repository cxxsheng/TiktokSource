package com.bytedance.ug.sdk.luckycat.lynx.videopro;

import X.C1156620g5x;
import android.content.Context;
import com.bytedance.ies.xelement.api.IXSyncResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.video.pro.LynxVideoUI;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes26.dex */
public final class LuckyCatVideoProCreator implements ILuckyCatBehaviorCreator {
    @Override // com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator
    public List<Behavior> create(final C1156620g5x c1156620g5x) {
        return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0qGP
            {
                super("x-video-pro");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                LynxVideoUI lynxVideoUI = new LynxVideoUI(lynxContext);
                lynxVideoUI.setResourceLoader(new IXSyncResourceLoader<XResourceLoadInfo>(c1156620g5x.LIZJ) { // from class: X.0qGM
                    public final String LIZ;

                    {
                        this.LIZ = str;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
                    @Override // com.bytedance.ies.xelement.api.IXSyncResourceLoader
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.bytedance.ies.xelement.api.XResourceLoadInfo loadResource(java.lang.String r8) throws org.json.JSONException {
                        /*
                            r7 = this;
                            java.lang.String r0 = r7.LIZ
                            r5 = 1
                            if (r0 == 0) goto L9a
                            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                            if (r0 != 0) goto L9a
                            java.lang.String r2 = r7.LIZ
                        Ld:
                            com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader r1 = com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader.INSTANCE
                            r3 = 0
                            r4 = 2
                            java.lang.String r0 = "default_bid"
                            com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService r2 = r1.with(r2, r0)
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "resourceLoader : "
                            r1.append(r0)
                            r1.append(r2)
                            com.bytedance.memoryx.StringBuilderCache.release(r1)
                            com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r1 = new com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig
                            java.lang.String r0 = ""
                            r1.<init>(r0)
                            com.bytedance.ies.bullet.service.base.ResourceInfo r6 = r2.loadSync(r8, r1)
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "resourceInfo : "
                            r1.append(r0)
                            r1.append(r6)
                            com.bytedance.memoryx.StringBuilderCache.release(r1)
                            com.bytedance.ies.xelement.api.XResourceLoadInfo r2 = new com.bytedance.ies.xelement.api.XResourceLoadInfo
                            android.net.Uri r1 = android.net.Uri.parse(r8)
                            java.lang.String r0 = "Uri.parse(resUrl)"
                            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                            r2.<init>(r1, r3, r3, r3)
                            if (r6 == 0) goto L98
                            java.lang.String r0 = r6.getFilePath()
                        L54:
                            r2.setResourcePath(r0)
                            if (r6 == 0) goto L96
                            com.bytedance.ies.bullet.service.base.ResourceType r0 = r6.getType()
                            if (r0 == 0) goto L96
                            int[] r1 = X.C1532300prt.LIZIZ
                            int r0 = r0.ordinal()
                            r0 = r1[r0]
                            if (r0 == r5) goto L93
                            if (r0 != r4) goto L96
                            com.bytedance.ies.xelement.api.XResourceType r0 = com.bytedance.ies.xelement.api.XResourceType.DISK
                        L6d:
                            r2.setResourceType(r0)
                            if (r6 == 0) goto La9
                            com.bytedance.ies.bullet.service.base.ResourceFrom r0 = r6.getFrom()
                            if (r0 == 0) goto La9
                            int[] r1 = X.C1532300prt.LIZ
                            int r0 = r0.ordinal()
                            r1 = r1[r0]
                            if (r1 == r5) goto La4
                            if (r1 == r4) goto La1
                            r0 = 3
                            if (r1 == r0) goto L9e
                            r0 = 4
                            if (r1 == r0) goto La7
                            r0 = 5
                            if (r1 == r0) goto La9
                            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                            r0.<init>()
                            throw r0
                        L93:
                            com.bytedance.ies.xelement.api.XResourceType r0 = com.bytedance.ies.xelement.api.XResourceType.ASSET
                            goto L6d
                        L96:
                            r0 = r3
                            goto L6d
                        L98:
                            r0 = r3
                            goto L54
                        L9a:
                            java.lang.String r2 = "luckycat"
                            goto Ld
                        L9e:
                            com.bytedance.ies.xelement.api.XResourceFrom r3 = com.bytedance.ies.xelement.api.XResourceFrom.CDN
                            goto La9
                        La1:
                            com.bytedance.ies.xelement.api.XResourceFrom r3 = com.bytedance.ies.xelement.api.XResourceFrom.BUILTIN
                            goto La9
                        La4:
                            com.bytedance.ies.xelement.api.XResourceFrom r3 = com.bytedance.ies.xelement.api.XResourceFrom.GECKO
                            goto La9
                        La7:
                            com.bytedance.ies.xelement.api.XResourceFrom r3 = com.bytedance.ies.xelement.api.XResourceFrom.BUILTIN
                        La9:
                            r2.setResourceFrom(r3)
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1547470qGM.loadResource(java.lang.String):java.lang.Object");
                    }
                });
                lynxVideoUI.setEngineFactory(new IVideoEngineFactory() { // from class: X.15WP
                    @Override // com.ss.android.videoshop.api.IVideoEngineFactory
                    public final TTVideoEngine newVideoEngine(Context context, int i, PlayEntity playEntity, IVideoContext iVideoContext) {
                        TTVideoEngine tTVideoEngine = new TTVideoEngine(context, i);
                        tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
                        tTVideoEngine.setIntOption(21, 1);
                        return tTVideoEngine;
                    }
                });
                return lynxVideoUI;
            }
        });
    }
}
