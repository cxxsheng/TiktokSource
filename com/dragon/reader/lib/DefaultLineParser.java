package com.dragon.reader.lib;

import android.graphics.Paint;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.range.DragonIntRange;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine;
import com.dragon.reader.parser.normal.line.AbsLineParser;
import java.util.List;

/* loaded from: classes43.dex */
public class DefaultLineParser extends AbsLineParser {
    public final ReaderClient LIZJ;

    @Override // com.dragon.reader.parser.normal.line.AbsLineParser
    public final boolean isForceIndent() {
        return true;
    }

    @Override // com.dragon.reader.parser.normal.line.AbsLineParser
    public final boolean useLocalParagraphId() {
        return false;
    }

    public LineText LIZ() {
        return new LineText();
    }

    public DefaultLineParser(ReaderClient readerClient) {
        super(readerClient);
        this.LIZJ = readerClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x02fb  */
    @Override // com.dragon.reader.parser.normal.line.AbsLineParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.dragon.reader.parser.normal.line.LineParserResult breakLine(com.dragon.reader.lib.model.LineParserArgs r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.DefaultLineParser.breakLine(com.dragon.reader.lib.model.LineParserArgs):com.dragon.reader.parser.normal.line.LineParserResult");
    }

    public void onParseSingleRawTextEnd(List<AbsDragonLine> list, IReaderConfig iReaderConfig) {
        AbsDragonLine absDragonLine = list.get(list.size() - 1);
        Margin margin = Margin.BOTTOM;
        absDragonLine.setMargin(margin, absDragonLine.getMargin(margin) + iReaderConfig.getParaPadding());
    }

    public void configLineText(LineText lineText, Paint paint, int i) {
        lineText.addAttrsRange(this.LIZJ, "color", Integer.valueOf(i), new DragonIntRange(0, lineText.length()));
    }
}
